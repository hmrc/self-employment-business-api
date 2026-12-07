/*
 * Copyright 2026 HM Revenue & Customs
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package v5.createAmendAnnualSubmission

import api.models.domain.TaxYear
import api.models.errors.{RuleTaxYearNotSupportedError, RuleTaxYearRangeInvalidError, TaxYearFormatError}
import api.utils.UnitSpec
import cats.data.Validated.{Invalid, Valid}
import v5.createAmendAnnualSubmission.CreateAmendAnnualSubmissionSchema.*

class CreateAmendAnnualSubmissionSchemaSpec extends UnitSpec {

  "schemaFor" should {
    "select a schema and return the resolved tax year" in {
      Seq(
        "2017-18" -> Def1,
        "2023-24" -> Def1,
        "2024-25" -> Def2,
        "2025-26" -> Def3,
        "2026-27" -> Def4,
        "2027-28" -> Def4
      ).foreach { case (year, schema) =>
        schemaFor(year) shouldBe Valid((schema, TaxYear.fromMtd(year)))
      }
    }

    "return tax year validation errors" in {
      schemaFor("bad") shouldBe Invalid(Seq(TaxYearFormatError))
      schemaFor("2023-25") shouldBe Invalid(Seq(RuleTaxYearRangeInvalidError))
      schemaFor("2016-17") shouldBe Invalid(Seq(RuleTaxYearNotSupportedError))
    }
  }

}

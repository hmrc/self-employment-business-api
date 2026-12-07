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

package v5.amendPeriodSummary

import api.config.MockAppConfig
import api.controllers.validators.{AlwaysErrorsValidator, Validator}
import api.models.errors.{RuleTaxYearNotSupportedError, RuleTaxYearRangeInvalidError, TaxYearFormatError}
import api.utils.UnitSpec
import cats.data.Validated.Invalid
import play.api.libs.json.Json
import v5.amendPeriodSummary.def1.Def1_AmendPeriodSummaryValidator
import v5.amendPeriodSummary.def2.Def2_AmendPeriodSummaryValidator
import v5.amendPeriodSummary.model.request.AmendPeriodSummaryRequestData

class AmendPeriodSummaryValidatorFactorySpec extends UnitSpec with MockAppConfig {

  private val validNino       = "AA123456A"
  private val validBusinessId = "XAIS12345678901"
  private val validPeriodId   = "2017-01-25_2017-02-28"

  private def validBody(startDate: String, endDate: String) =
    Json.parse(s"""
                  |{
                  |   "periodDates": {
                  |     "periodStartDate": "$startDate",
                  |     "periodEndDate": "$endDate"
                  |   },
                  |   "periodIncome": {},
                  |   "periodExpenses": {},
                  |   "periodDisallowableExpenses": {}
                  |}
                  |""".stripMargin)

  private val validatorFactory = new AmendPeriodSummaryValidatorFactory

  "validator()" when {

    "given a pre-TYS tax year param" should {
      "return the Validator for schema definition 1 (non-TYS)" in {
        val requestBody = validBody("2019-08-24", "2020-08-24")
        val result: Validator[AmendPeriodSummaryRequestData] =
          validatorFactory.validator(validNino, validBusinessId, validPeriodId, taxYear = "2019-20", requestBody)
        result shouldBe a[Def1_AmendPeriodSummaryValidator]
      }

      "given a valid tax year parameter (2023-24, TYS)" should {
        "return the Validator for schema definition 2" in {
          val requestBody = validBody("2023-08-24", "2024-08-24")
          val result: Validator[AmendPeriodSummaryRequestData] =
            validatorFactory.validator(validNino, validBusinessId, validPeriodId, taxYear = "2023-24", requestBody)
          result shouldBe a[Def2_AmendPeriodSummaryValidator]
        }
      }

      "given a request where no valid schema could be determined" should {
        "return a validator returning the errors" in {
          Seq("BAD_TAX_YEAR" -> TaxYearFormatError, "2023-25" -> RuleTaxYearRangeInvalidError, "2025-26" -> RuleTaxYearNotSupportedError)
            .foreach { case (year, error) =>
              val result = validatorFactory.validator("bad", "bad", "bad", year, Json.obj())
              result shouldBe an[AlwaysErrorsValidator]
              result.validate shouldBe Invalid(Seq(error))
            }
        }
      }

    }

  }

}

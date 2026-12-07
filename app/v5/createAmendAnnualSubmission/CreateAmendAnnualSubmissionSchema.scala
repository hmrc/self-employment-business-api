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

import api.controllers.validators.resolvers.ResolveDetailedTaxYear
import api.models.domain.TaxYear
import api.models.errors.MtdError
import cats.data.Validated
import config.SeBusinessConfig

import scala.math.Ordered.orderingToOrdered

sealed trait CreateAmendAnnualSubmissionSchema

object CreateAmendAnnualSubmissionSchema {
  case object Def1 extends CreateAmendAnnualSubmissionSchema
  case object Def2 extends CreateAmendAnnualSubmissionSchema
  case object Def3 extends CreateAmendAnnualSubmissionSchema
  case object Def4 extends CreateAmendAnnualSubmissionSchema

  private val resolveTaxYear = ResolveDetailedTaxYear(minimumTaxYear = SeBusinessConfig.minimumTaxYear)

  def schemaFor(taxYear: String): Validated[Seq[MtdError], (CreateAmendAnnualSubmissionSchema, TaxYear)] =
    resolveTaxYear(taxYear).map { resolved =>
      val schema =
        if (resolved >= TaxYear.fromMtd("2026-27")) Def4
        else if (resolved == TaxYear.fromMtd("2025-26")) Def3
        else if (resolved == TaxYear.fromMtd("2024-25")) Def2
        else Def1
      (schema, resolved)
    }

}

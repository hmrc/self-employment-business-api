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

package v5.retrievePeriodSummary

import api.controllers.validators.Validator
import cats.data.Validated.{Invalid, Valid}
import v5.retrievePeriodSummary.RetrievePeriodSummarySchema.{Def1, Def2}
import v5.retrievePeriodSummary.def1.Def1_RetrievePeriodSummaryValidator
import v5.retrievePeriodSummary.def2.Def2_RetrievePeriodSummaryValidator
import v5.retrievePeriodSummary.model.request.RetrievePeriodSummaryRequestData

import javax.inject.Singleton

@Singleton
class RetrievePeriodSummaryValidatorFactory {

  def validator(nino: String, businessId: String, periodId: String, taxYear: String): Validator[RetrievePeriodSummaryRequestData] = {

    RetrievePeriodSummarySchema.schemaFor(taxYear) match {
      case Valid((Def1, resolved)) => new Def1_RetrievePeriodSummaryValidator(nino, businessId, periodId, resolved)
      case Valid((Def2, resolved)) => new Def2_RetrievePeriodSummaryValidator(nino, businessId, periodId, resolved)
      case Invalid(errors)         => Validator.returningErrors(errors)
    }

  }

}

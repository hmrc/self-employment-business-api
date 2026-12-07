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

package v5.retrieveAnnualSubmission

import api.controllers.validators.Validator
import api.models.errors.MtdError
import cats.data.Validated.{Invalid, Valid}
import v5.retrieveAnnualSubmission.RetrieveAnnualSubmissionSchema.{Def1, Def2, Def3, Def4}
import v5.retrieveAnnualSubmission.def1.Def1_RetrieveAnnualSubmissionValidator
import v5.retrieveAnnualSubmission.def2.Def2_RetrieveAnnualSubmissionValidator
import v5.retrieveAnnualSubmission.def3.Def3_RetrieveAnnualSubmissionValidator
import v5.retrieveAnnualSubmission.def4.Def4_RetrieveAnnualSubmissionValidator
import v5.retrieveAnnualSubmission.model.request.RetrieveAnnualSubmissionRequestData

import javax.inject.{Inject, Singleton}

@Singleton
class RetrieveAnnualSubmissionValidatorFactory @Inject() {

  def validator(nino: String, businessId: String, taxYear: String): Validator[RetrieveAnnualSubmissionRequestData] =
    RetrieveAnnualSubmissionSchema.schemaFor(taxYear) match {
      case Valid((Def1, resolved))        => new Def1_RetrieveAnnualSubmissionValidator(nino, businessId, resolved)
      case Valid((Def2, resolved))        => new Def2_RetrieveAnnualSubmissionValidator(nino, businessId, resolved)
      case Valid((Def3, resolved))        => new Def3_RetrieveAnnualSubmissionValidator(nino, businessId, resolved)
      case Valid((Def4, resolved))        => new Def4_RetrieveAnnualSubmissionValidator(nino, businessId, resolved)
      case Invalid(errors: Seq[MtdError]) => Validator.returningErrors(errors)
    }

}

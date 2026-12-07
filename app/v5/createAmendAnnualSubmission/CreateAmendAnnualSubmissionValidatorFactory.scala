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

import api.controllers.validators.Validator
import api.controllers.validators.common.InvalidResultValidator
import api.models.errors.RuleIncorrectOrEmptyBodyError
import cats.data.Validated.{Invalid, Valid}
import play.api.libs.json.{JsObject, JsValue}
import v5.createAmendAnnualSubmission.CreateAmendAnnualSubmissionSchema.{Def1, Def2, Def3, Def4}
import v5.createAmendAnnualSubmission.def1.Def1_CreateAmendAnnualSubmissionValidator
import v5.createAmendAnnualSubmission.def2.Def2_CreateAmendAnnualSubmissionValidator
import v5.createAmendAnnualSubmission.def3.Def3_CreateAmendAnnualSubmissionValidator
import v5.createAmendAnnualSubmission.def4.Def4_CreateAmendAnnualSubmissionValidator
import v5.createAmendAnnualSubmission.model.request.CreateAmendAnnualSubmissionRequestData

import javax.inject.Singleton

@Singleton
class CreateAmendAnnualSubmissionValidatorFactory {

  private val emptyBodyValidator = InvalidResultValidator[CreateAmendAnnualSubmissionRequestData](RuleIncorrectOrEmptyBodyError)

  def validator(nino: String, businessId: String, taxYear: String, body: JsValue): Validator[CreateAmendAnnualSubmissionRequestData] = {

    CreateAmendAnnualSubmissionSchema.schemaFor(taxYear) match {
      case Invalid(errors)                    => Validator.returningErrors(errors)
      case Valid(_) if body == JsObject.empty => emptyBodyValidator
      case Valid((Def1, resolved))            => new Def1_CreateAmendAnnualSubmissionValidator(nino, businessId, resolved, body)
      case Valid((Def2, resolved))            => new Def2_CreateAmendAnnualSubmissionValidator(nino, businessId, resolved, body)
      case Valid((Def3, resolved))            => new Def3_CreateAmendAnnualSubmissionValidator(nino, businessId, resolved, body)
      case Valid((Def4, resolved))            => new Def4_CreateAmendAnnualSubmissionValidator(nino, businessId, resolved, body)
    }
  }

}

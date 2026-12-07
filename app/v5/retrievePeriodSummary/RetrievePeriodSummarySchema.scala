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

import api.controllers.validators.resolvers.ResolveTaxYear
import api.models.domain.TaxYear
import api.models.errors.{MtdError, RuleTaxYearNotSupportedError}
import api.schema.DownstreamReadable
import cats.data.Validated
import cats.data.Validated.{Invalid, Valid}
import play.api.libs.json.Reads
import v5.retrievePeriodSummary.model.response.{Def1_RetrievePeriodSummaryResponse, Def2_RetrievePeriodSummaryResponse, RetrievePeriodSummaryResponse}

import scala.math.Ordered.orderingToOrdered

sealed trait RetrievePeriodSummarySchema extends DownstreamReadable[RetrievePeriodSummaryResponse]

object RetrievePeriodSummarySchema {

  case object Def1 extends RetrievePeriodSummarySchema {
    type DownstreamResp = Def1_RetrievePeriodSummaryResponse
    val connectorReads: Reads[DownstreamResp] = Def1_RetrievePeriodSummaryResponse.reads
  }

  case object Def2 extends RetrievePeriodSummarySchema {
    type DownstreamResp = Def2_RetrievePeriodSummaryResponse
    val connectorReads: Reads[DownstreamResp] = Def2_RetrievePeriodSummaryResponse.reads
  }

  def schemaFor(taxYearString: String): Validated[Seq[MtdError], (RetrievePeriodSummarySchema, TaxYear)] =
    ResolveTaxYear(taxYearString) andThen { taxYear =>
      if (taxYear <= TaxYear.fromMtd("2022-23")) Valid((Def1, taxYear))
      else if (taxYear <= TaxYear.fromMtd("2024-25")) Valid((Def2, taxYear))
      else Invalid(Seq(RuleTaxYearNotSupportedError))
    }

}

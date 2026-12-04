/*
 * Copyright 2024 HM Revenue & Customs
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

package v5.retrieveCumulativePeriodSummary.model.response

import play.api.libs.json.{JsPath, Json, OWrites, Reads}

case class RetrieveCumulativePeriodSummaryResponse(
    periodDates: Retrieve_PeriodDates,
    periodIncome: Option[Retrieve_PeriodIncome],
    periodExpenses: Option[Retrieve_PeriodExpenses],
    periodDisallowableExpenses: Option[Retrieve_PeriodDisallowableExpenses]
)

object RetrieveCumulativePeriodSummaryResponse {

  implicit val reads: Reads[RetrieveCumulativePeriodSummaryResponse] = for {
    periodDates                <- (JsPath \ "selfEmploymentPeriodDates").read[Retrieve_PeriodDates]
    periodIncome               <- (JsPath \ "selfEmploymentPeriodIncome").readNullable[Retrieve_PeriodIncome]
    periodExpenses             <- (JsPath \ "selfEmploymentPeriodDeductions").readNullable[Retrieve_PeriodExpenses]
    periodDisallowableExpenses <- (JsPath \ "selfEmploymentPeriodDeductions").readNullable[Retrieve_PeriodDisallowableExpenses]
  } yield {
    RetrieveCumulativePeriodSummaryResponse(
      periodDates = periodDates,
      periodIncome = if (periodIncome.exists(_.isEmptyObject)) None else periodIncome,
      periodExpenses = if (periodExpenses.exists(_.isEmptyObject)) None else periodExpenses,
      periodDisallowableExpenses = if (periodDisallowableExpenses.exists(_.isEmptyObject)) None else periodDisallowableExpenses
    )
  }

  implicit val writes: OWrites[RetrieveCumulativePeriodSummaryResponse] = Json.writes[RetrieveCumulativePeriodSummaryResponse]

}

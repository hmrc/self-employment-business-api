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

package v5.retrieveCumulativePeriodSummary.model.response

import api.config.MockAppConfig
import api.utils.UnitSpec
import play.api.libs.json.Json
import v5.retrieveCumulativePeriodSummary.model.RetrieveCumulativePeriodSummaryFixture

class RetrieveCumulativePeriodSummaryResponseSpec extends UnitSpec with MockAppConfig with RetrieveCumulativePeriodSummaryFixture {

  "round trip" should {
    "return mtd json" when {
      "passed valid full downstream json" in {
        Json.toJson(downstreamFullJson.as[RetrieveCumulativePeriodSummaryResponse]).shouldBe(mtdFullJson)
      }
      "passed valid consolidated downstream json" in {
        Json.toJson(downstreamConsolidatedJson.as[RetrieveCumulativePeriodSummaryResponse]).shouldBe(mtdConsolidatedJson)
      }
      "passed valid minimal downstream json" in {
        Json.toJson(downstreamMinimalJson.as[RetrieveCumulativePeriodSummaryResponse]).shouldBe(mtdMinimalJson)
      }
    }
  }

}

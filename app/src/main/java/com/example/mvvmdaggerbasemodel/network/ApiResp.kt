package com.example.mvvmdaggerbasemodel.network

import androidx.annotation.Keep
import com.google.gson.annotations.SerializedName

@Keep
data class ApiResp<T>(
    @SerializedName("data") val data: T? = null,
    @SerializedName("response") var response: String? = "",
    @SerializedName("responseCode") val responseCode: Int? = null,
    @SerializedName("options") val options: Options? = null,
    @SerializedName("paginate") val paginate: Paginate? = null,
    @SerializedName("lead_code") var leadCode: String? = "",
    @SerializedName("action_name") var actionName: String? = ""
)

@Keep
data class Options(
    @SerializedName("validation") val validation: List<String>? = null,
    @SerializedName("original_location_name_before_change") val originalLocationNameBeforeChange: String? = null,
    @SerializedName("is_slot_window_display") val isSlotWindowDisplay: String? = null,
    @SerializedName("alert_header_msg") val alertHeaderMsg: String? = null,
    @SerializedName("error_msg") val errorMsg: String? = null,
    @SerializedName("tip_title") val tipTitle: String? = null,
    @SerializedName("tip_text") val tipText: String? = null,
    @SerializedName("morning_title") val morningTitle: String? = null,
    @SerializedName("morning_text") val morningText: String? = null,
    @SerializedName("morning_timer_text") val morningTimerText: String? = null,
    @SerializedName("evening_title") val eveningTitle: String? = null,
    @SerializedName("evening_text") val eveningText: String? = null,
    @SerializedName("evening_timer_text") val eveningTimerText: String? = null,
    @SerializedName("is_morning_session_display") val isMorningSessionDisplay: String? = null,
    @SerializedName("is_evening_session_display") val isEveningSessionDisplay: String? = null,
    var isExpanded: Boolean = false,
    @SerializedName("operation_remark_types") val extraFuelRemarksType: List<ExtraFuelRemarksType>? = null,
    @SerializedName("operation_remark_sub_types") val extraFuelSubRemarksType: List<String>? = null,
)

@Keep
data class ExtraFuelRemarksType(
    @SerializedName("id") val id: String? = null,
    @SerializedName("name") val name: String? = null
)

@Keep
data class Paginate(
    @SerializedName("per_page") val perPage: String? = "",
    @SerializedName("first_page_url") val firstPageUrl: String? = "",
    @SerializedName("total") val total: String? = "",
    @SerializedName("last_page") val lastPage: String? = "",
    @SerializedName("last_page_url") val lastPageUrl: String? = "",
    @SerializedName("next_page_url") val nextPageUrl: String? = "",
    @SerializedName("prev_page_url") val prevPageUrl: String? = "",
    @SerializedName("current_page") val currentPage: String? = ""
)

object ResponseCode {
    const val SUCCESS_CODE = 200
    const val ERROR_CODE = 400
}

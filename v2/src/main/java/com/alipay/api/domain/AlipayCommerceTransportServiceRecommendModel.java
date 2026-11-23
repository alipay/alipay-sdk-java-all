package com.alipay.api.domain;

import java.util.List;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;

/**
 * 公共出行服务推荐
 *
 * @author auto create
 * @since 1.0, 2026-11-03 11:34:14
 */
public class AlipayCommerceTransportServiceRecommendModel extends AlipayObject {

	private static final long serialVersionUID = 2438126919925214825L;

	/**
	 * 卡号，选填。未传或未查到不影响按issue_id推荐；issue_id与card_no至少传一项。
	 */
	@ApiField("card_no")
	private String cardNo;

	/**
	 * 华为卡发行方标识，优先用于识别卡类型；卡号用于补查用户信息。未传时按卡号识别。
	 */
	@ApiField("issue_id")
	private String issueId;

	/**
	 * SM2 C1C3C2 加密的经纬度（经度,纬度），Base64 编码，须与 location_key_id 同时传入
	 */
	@ApiField("location_ciphertext")
	private String locationCiphertext;

	/**
	 * 经纬度密文使用的公钥版本，须与location_ciphertext同时传入
	 */
	@ApiField("location_key_id")
	private String locationKeyId;

	/**
	 * 本月乘车金额，字符串，单位元
	 */
	@ApiField("mtd_amount")
	private String mtdAmount;

	/**
	 * 商户请求号
	 */
	@ApiField("out_request_no")
	private String outRequestNo;

	/**
	 * 站点名称
	 */
	@ApiField("station")
	private String station;

	/**
	 * 近期乘车记录列表，最多100条
	 */
	@ApiListField("travel_log_list")
	@ApiField("transport_service_recommend_travel_log")
	private List<TransportServiceRecommendTravelLog> travelLogList;

	public String getCardNo() {
		return this.cardNo;
	}
	public void setCardNo(String cardNo) {
		this.cardNo = cardNo;
	}

	public String getIssueId() {
		return this.issueId;
	}
	public void setIssueId(String issueId) {
		this.issueId = issueId;
	}

	public String getLocationCiphertext() {
		return this.locationCiphertext;
	}
	public void setLocationCiphertext(String locationCiphertext) {
		this.locationCiphertext = locationCiphertext;
	}

	public String getLocationKeyId() {
		return this.locationKeyId;
	}
	public void setLocationKeyId(String locationKeyId) {
		this.locationKeyId = locationKeyId;
	}

	public String getMtdAmount() {
		return this.mtdAmount;
	}
	public void setMtdAmount(String mtdAmount) {
		this.mtdAmount = mtdAmount;
	}

	public String getOutRequestNo() {
		return this.outRequestNo;
	}
	public void setOutRequestNo(String outRequestNo) {
		this.outRequestNo = outRequestNo;
	}

	public String getStation() {
		return this.station;
	}
	public void setStation(String station) {
		this.station = station;
	}

	public List<TransportServiceRecommendTravelLog> getTravelLogList() {
		return this.travelLogList;
	}
	public void setTravelLogList(List<TransportServiceRecommendTravelLog> travelLogList) {
		this.travelLogList = travelLogList;
	}

}

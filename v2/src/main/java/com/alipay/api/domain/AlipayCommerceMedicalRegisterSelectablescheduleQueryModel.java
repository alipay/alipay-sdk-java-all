package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 查询医生可选预约信息
 *
 * @author auto create
 * @since 1.0, 2026-11-17 11:17:59
 */
public class AlipayCommerceMedicalRegisterSelectablescheduleQueryModel extends AlipayObject {

	private static final long serialVersionUID = 7648698433617483496L;

	/**
	 * 机构智能体id
	 */
	@ApiField("agent_id")
	private String agentId;

	/**
	 * 支付宝用户ID
	 */
	@ApiField("alipay_user_id")
	private String alipayUserId;

	/**
	 * 来源渠道， 健康管家渠道码：HEALTH_BUTLER_REGISTER 安诊儿： AN_ZHEN_ER_REGISTER 挂号频道： CHANNEL_SEARCH_REGISTER SINGLE_HOS_NFYKDZJ 珠江医院（扁鹊单院版）
	 */
	@ApiField("channel")
	private String channel;

	/**
	 * 城市编码
	 */
	@ApiField("city_code")
	private String cityCode;

	/**
	 * 科室id
	 */
	@ApiField("department_id")
	private String departmentId;

	/**
	 * 灵知医生id
	 */
	@ApiField("doctor_inner_id")
	private String doctorInnerId;

	/**
	 * 筛选项
	 */
	@ApiField("filter_item")
	private FilterItem filterItem;

	/**
	 * 医院id
	 */
	@ApiField("hospital_id")
	private String hospitalId;

	/**
	 * 服务商编码
	 */
	@ApiField("isv_code")
	private String isvCode;

	/**
	 * LBS维度
	 */
	@ApiField("latitude")
	private String latitude;

	/**
	 * LBS经度
	 */
	@ApiField("longitude")
	private String longitude;

	/**
	 * 用于标记支付宝用户在应用下的唯一标识
	 */
	@ApiField("open_id")
	private String openId;

	/**
	 * 分页key
	 */
	@ApiField("page_key")
	private String pageKey;

	/**
	 * 平台编码
	 */
	@ApiField("platform_code")
	private String platformCode;

	/**
	 * MAIN: 主agent SUB: 子agent
	 */
	@ApiField("query_agent_type")
	private String queryAgentType;

	/**
	 * 医生可选预约信息查询请求属性
	 */
	@ApiField("req_prop")
	private String reqProp;

	/**
	 * 场景编码，枚举值 管家APP: HEALTH_BUTLER_APP 管家小程序：HEALTH_BUTLER 安诊儿APP: AN_ZHEN_ER_APP 安诊儿小程序 AN_ZHEN_ER 挂号频道小程序 CHANNEL_SEARCH_REGISTER SINGLE_HOS_NFYKDZJ_APP_SCENE 珠江医院（扁鹊单院版APP） SINGLE_HOS_NFYKDZJ_SCENE 珠江医院（扁鹊单院版小程序）
	 */
	@ApiField("scene_code")
	private String sceneCode;

	/**
	 * 二级缓存key
	 */
	@ApiField("second_page_key")
	private String secondPageKey;

	public String getAgentId() {
		return this.agentId;
	}
	public void setAgentId(String agentId) {
		this.agentId = agentId;
	}

	public String getAlipayUserId() {
		return this.alipayUserId;
	}
	public void setAlipayUserId(String alipayUserId) {
		this.alipayUserId = alipayUserId;
	}

	public String getChannel() {
		return this.channel;
	}
	public void setChannel(String channel) {
		this.channel = channel;
	}

	public String getCityCode() {
		return this.cityCode;
	}
	public void setCityCode(String cityCode) {
		this.cityCode = cityCode;
	}

	public String getDepartmentId() {
		return this.departmentId;
	}
	public void setDepartmentId(String departmentId) {
		this.departmentId = departmentId;
	}

	public String getDoctorInnerId() {
		return this.doctorInnerId;
	}
	public void setDoctorInnerId(String doctorInnerId) {
		this.doctorInnerId = doctorInnerId;
	}

	public FilterItem getFilterItem() {
		return this.filterItem;
	}
	public void setFilterItem(FilterItem filterItem) {
		this.filterItem = filterItem;
	}

	public String getHospitalId() {
		return this.hospitalId;
	}
	public void setHospitalId(String hospitalId) {
		this.hospitalId = hospitalId;
	}

	public String getIsvCode() {
		return this.isvCode;
	}
	public void setIsvCode(String isvCode) {
		this.isvCode = isvCode;
	}

	public String getLatitude() {
		return this.latitude;
	}
	public void setLatitude(String latitude) {
		this.latitude = latitude;
	}

	public String getLongitude() {
		return this.longitude;
	}
	public void setLongitude(String longitude) {
		this.longitude = longitude;
	}

	public String getOpenId() {
		return this.openId;
	}
	public void setOpenId(String openId) {
		this.openId = openId;
	}

	public String getPageKey() {
		return this.pageKey;
	}
	public void setPageKey(String pageKey) {
		this.pageKey = pageKey;
	}

	public String getPlatformCode() {
		return this.platformCode;
	}
	public void setPlatformCode(String platformCode) {
		this.platformCode = platformCode;
	}

	public String getQueryAgentType() {
		return this.queryAgentType;
	}
	public void setQueryAgentType(String queryAgentType) {
		this.queryAgentType = queryAgentType;
	}

	public String getReqProp() {
		return this.reqProp;
	}
	public void setReqProp(String reqProp) {
		this.reqProp = reqProp;
	}

	public String getSceneCode() {
		return this.sceneCode;
	}
	public void setSceneCode(String sceneCode) {
		this.sceneCode = sceneCode;
	}

	public String getSecondPageKey() {
		return this.secondPageKey;
	}
	public void setSecondPageKey(String secondPageKey) {
		this.secondPageKey = secondPageKey;
	}

}

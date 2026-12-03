package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 根据城市和定位获取可挂号医院列表
 *
 * @author auto create
 * @since 1.0, 2026-11-18 15:17:57
 */
public class AlipayCommerceMedicalRegisterHospitallistQueryModel extends AlipayObject {

	private static final long serialVersionUID = 2354551332885343476L;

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
	 * 会话id
	 */
	@ApiField("chat_id")
	private String chatId;

	/**
	 * 城市编码
	 */
	@ApiField("city_code")
	private String cityCode;

	/**
	 * 区县编码
	 */
	@ApiField("district_code")
	private String districtCode;

	/**
	 * 筛选项
	 */
	@ApiField("filter_item")
	private RegisterFilterItem filterItem;

	/**
	 * 行业医院机构Id, 针对医院机构搜索意图
	 */
	@ApiField("hos_institution_code")
	private String hosInstitutionCode;

	/**
	 * 行业医院id
	 */
	@ApiField("hos_uniq_code")
	private String hosUniqCode;

	/**
	 * 医院名称
	 */
	@ApiField("hospital_name")
	private String hospitalName;

	/**
	 * 服务商编码
	 */
	@ApiField("isv_code")
	private String isvCode;

	/**
	 * LBS纬度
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
	 * 当前页数
	 */
	@ApiField("page_no")
	private Long pageNo;

	/**
	 * 每页大小
	 */
	@ApiField("page_size")
	private Long pageSize;

	/**
	 * 平台编码
	 */
	@ApiField("platform_code")
	private String platformCode;

	/**
	 * 省份编码
	 */
	@ApiField("province_code")
	private String provinceCode;

	/**
	 * 搜索关键词
	 */
	@ApiField("query")
	private String query;

	/**
	 * MAIN: 主agent SUB: 子agent
	 */
	@ApiField("query_agent_type")
	private String queryAgentType;

	/**
	 * 可挂号医院列表查询请求属性
	 */
	@ApiField("req_prop")
	private String reqProp;

	/**
	 * 场景编码，枚举值 管家APP: HEALTH_BUTLER_APP 管家小程序：HEALTH_BUTLER 安诊儿APP: AN_ZHEN_ER_APP 安诊儿小程序 AN_ZHEN_ER 挂号频道小程序 CHANNEL_SEARCH_REGISTER SINGLE_HOS_NFYKDZJ_APP_SCENE 珠江医院（扁鹊单院版APP） SINGLE_HOS_NFYKDZJ_SCENE 珠江医院（扁鹊单院版小程序）
	 */
	@ApiField("scene_code")
	private String sceneCode;

	/**
	 * 二级缓存key 1. 列表查询后，下拉列表是需回传 2. 更改筛选项时，重置该参数
	 */
	@ApiField("second_page_key")
	private String secondPageKey;

	/**
	 * 排序类型
COMPREHENSIVE :综合排序
DISTANCE_FIRST:医院距离优先
SPECIFIC:口碑专科

	 */
	@ApiField("sort_type")
	private String sortType;

	/**
	 * 标准科室名称
	 */
	@ApiField("univ_department_name")
	private String univDepartmentName;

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

	public String getChatId() {
		return this.chatId;
	}
	public void setChatId(String chatId) {
		this.chatId = chatId;
	}

	public String getCityCode() {
		return this.cityCode;
	}
	public void setCityCode(String cityCode) {
		this.cityCode = cityCode;
	}

	public String getDistrictCode() {
		return this.districtCode;
	}
	public void setDistrictCode(String districtCode) {
		this.districtCode = districtCode;
	}

	public RegisterFilterItem getFilterItem() {
		return this.filterItem;
	}
	public void setFilterItem(RegisterFilterItem filterItem) {
		this.filterItem = filterItem;
	}

	public String getHosInstitutionCode() {
		return this.hosInstitutionCode;
	}
	public void setHosInstitutionCode(String hosInstitutionCode) {
		this.hosInstitutionCode = hosInstitutionCode;
	}

	public String getHosUniqCode() {
		return this.hosUniqCode;
	}
	public void setHosUniqCode(String hosUniqCode) {
		this.hosUniqCode = hosUniqCode;
	}

	public String getHospitalName() {
		return this.hospitalName;
	}
	public void setHospitalName(String hospitalName) {
		this.hospitalName = hospitalName;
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

	public Long getPageNo() {
		return this.pageNo;
	}
	public void setPageNo(Long pageNo) {
		this.pageNo = pageNo;
	}

	public Long getPageSize() {
		return this.pageSize;
	}
	public void setPageSize(Long pageSize) {
		this.pageSize = pageSize;
	}

	public String getPlatformCode() {
		return this.platformCode;
	}
	public void setPlatformCode(String platformCode) {
		this.platformCode = platformCode;
	}

	public String getProvinceCode() {
		return this.provinceCode;
	}
	public void setProvinceCode(String provinceCode) {
		this.provinceCode = provinceCode;
	}

	public String getQuery() {
		return this.query;
	}
	public void setQuery(String query) {
		this.query = query;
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

	public String getSortType() {
		return this.sortType;
	}
	public void setSortType(String sortType) {
		this.sortType = sortType;
	}

	public String getUnivDepartmentName() {
		return this.univDepartmentName;
	}
	public void setUnivDepartmentName(String univDepartmentName) {
		this.univDepartmentName = univDepartmentName;
	}

}

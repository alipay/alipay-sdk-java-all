package com.alipay.api.domain;

import java.util.List;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;

/**
 * null
 *
 * @author auto create
 * @since 1.0, 2026-11-18 15:17:57
 */
public class RegisterHospitalInfoDTO extends AlipayObject {

	private static final long serialVersionUID = 1853427872122422242L;

	/**
	 * 医院地址
	 */
	@ApiField("address")
	private String address;

	/**
	 * 非直连号源，光华服务编码
	 */
	@ApiField("app_code")
	private String appCode;

	/**
	 * 非直连号源，光华服务名称
	 */
	@ApiField("app_name")
	private String appName;

	/**
	 * 院区名称
	 */
	@ApiField("campus_name")
	private String campusName;

	/**
	 * 医院类型 MAIN_CAMPUS 主院区 BRANCH_AREA 分院区
	 */
	@ApiField("campus_type")
	private String campusType;

	/**
	 * null
	 */
	@ApiListField("depart_feature")
	@ApiField("string")
	private List<String> departFeature;

	/**
	 * null
	 */
	@ApiListField("department")
	@ApiField("string")
	private List<String> department;

	/**
	 * 医院详情页链接 直连号源：跳转至医院科室列表页 非直连号源：跳转至频道医院挂号主页
	 */
	@ApiField("detail_url")
	private String detailUrl;

	/**
	 * 直连链接类型：HOS_MAIN_URL：医院主页链接，HOS_DEPART_URL：医院科室列表链接
	 */
	@ApiField("detail_url_type")
	private String detailUrlType;

	/**
	 * 医院距离 单位：米
	 */
	@ApiField("distance")
	private String distance;

	/**
	 * null
	 */
	@ApiListField("feature")
	@ApiField("string")
	private List<String> feature;

	/**
	 * 医院id
	 */
	@ApiField("hospital_id")
	private String hospitalId;

	/**
	 * 医院简介
	 */
	@ApiField("hospital_introduction")
	private String hospitalIntroduction;

	/**
	 * 医院级别 ALL：全部 三甲：THIRD_CLASS 三级：THREE_LEVEL 二级：SECOND_LEVEL 一级：FIRST_LEVEL 社区卫生服务中心：HEALTH_CENTER 其他：OTHER
	 */
	@ApiField("hospital_level")
	private String hospitalLevel;

	/**
	 * 医院头像
	 */
	@ApiField("hospital_logo")
	private String hospitalLogo;

	/**
	 * 医院名称
	 */
	@ApiField("hospital_name")
	private String hospitalName;

	/**
	 * 行业医院id
	 */
	@ApiField("hospital_uniq_code")
	private String hospitalUniqCode;

	/**
	 * 机构编码
	 */
	@ApiField("institution_code")
	private String institutionCode;

	/**
	 * 服务商编码
	 */
	@ApiField("isv_code")
	private String isvCode;

	/**
	 * 医院位置纬度
	 */
	@ApiField("latitude")
	private String latitude;

	/**
	 * 医院位置经度
	 */
	@ApiField("longitude")
	private String longitude;

	/**
	 * 平台编码
	 */
	@ApiField("platform_code")
	private String platformCode;

	/**
	 * 1直连 0非直连
	 */
	@ApiField("register_flag")
	private String registerFlag;

	public String getAddress() {
		return this.address;
	}
	public void setAddress(String address) {
		this.address = address;
	}

	public String getAppCode() {
		return this.appCode;
	}
	public void setAppCode(String appCode) {
		this.appCode = appCode;
	}

	public String getAppName() {
		return this.appName;
	}
	public void setAppName(String appName) {
		this.appName = appName;
	}

	public String getCampusName() {
		return this.campusName;
	}
	public void setCampusName(String campusName) {
		this.campusName = campusName;
	}

	public String getCampusType() {
		return this.campusType;
	}
	public void setCampusType(String campusType) {
		this.campusType = campusType;
	}

	public List<String> getDepartFeature() {
		return this.departFeature;
	}
	public void setDepartFeature(List<String> departFeature) {
		this.departFeature = departFeature;
	}

	public List<String> getDepartment() {
		return this.department;
	}
	public void setDepartment(List<String> department) {
		this.department = department;
	}

	public String getDetailUrl() {
		return this.detailUrl;
	}
	public void setDetailUrl(String detailUrl) {
		this.detailUrl = detailUrl;
	}

	public String getDetailUrlType() {
		return this.detailUrlType;
	}
	public void setDetailUrlType(String detailUrlType) {
		this.detailUrlType = detailUrlType;
	}

	public String getDistance() {
		return this.distance;
	}
	public void setDistance(String distance) {
		this.distance = distance;
	}

	public List<String> getFeature() {
		return this.feature;
	}
	public void setFeature(List<String> feature) {
		this.feature = feature;
	}

	public String getHospitalId() {
		return this.hospitalId;
	}
	public void setHospitalId(String hospitalId) {
		this.hospitalId = hospitalId;
	}

	public String getHospitalIntroduction() {
		return this.hospitalIntroduction;
	}
	public void setHospitalIntroduction(String hospitalIntroduction) {
		this.hospitalIntroduction = hospitalIntroduction;
	}

	public String getHospitalLevel() {
		return this.hospitalLevel;
	}
	public void setHospitalLevel(String hospitalLevel) {
		this.hospitalLevel = hospitalLevel;
	}

	public String getHospitalLogo() {
		return this.hospitalLogo;
	}
	public void setHospitalLogo(String hospitalLogo) {
		this.hospitalLogo = hospitalLogo;
	}

	public String getHospitalName() {
		return this.hospitalName;
	}
	public void setHospitalName(String hospitalName) {
		this.hospitalName = hospitalName;
	}

	public String getHospitalUniqCode() {
		return this.hospitalUniqCode;
	}
	public void setHospitalUniqCode(String hospitalUniqCode) {
		this.hospitalUniqCode = hospitalUniqCode;
	}

	public String getInstitutionCode() {
		return this.institutionCode;
	}
	public void setInstitutionCode(String institutionCode) {
		this.institutionCode = institutionCode;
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

	public String getPlatformCode() {
		return this.platformCode;
	}
	public void setPlatformCode(String platformCode) {
		this.platformCode = platformCode;
	}

	public String getRegisterFlag() {
		return this.registerFlag;
	}
	public void setRegisterFlag(String registerFlag) {
		this.registerFlag = registerFlag;
	}

}

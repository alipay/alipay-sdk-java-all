package com.alipay.api.domain;

import java.util.List;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;

/**
 * 按费控使用规则查询企业码门店时返回的单家门店详情，包含门店基本信息、地址、经营类目、门头照、联系方式、营业时间，以及是否有营业执照和工商登记是否存续。
 *
 * @author auto create
 * @since 1.0, 2026-12-17 14:23:51
 */
public class ShopPoolRuleShopDetail extends AlipayObject {

	private static final long serialVersionUID = 6625381819582155432L;

	/**
	 * 门店位置准确度。HIGH 为高，MIDDLE 为中，LOW 为低。
	 */
	@ApiField("accuracy_level")
	private String accuracyLevel;

	/**
	 * 门店档案中的营业时间。
	 */
	@ApiField("business_duration")
	private String businessDuration;

	/**
	 * 门店所在城市的行政区编码。
	 */
	@ApiField("city_id")
	private String cityId;

	/**
	 * 门店所在城市名称。
	 */
	@ApiField("city_name")
	private String cityName;

	/**
	 * 门店所在区县的行政区编码。
	 */
	@ApiField("district_id")
	private String districtId;

	/**
	 * 门店所在区县名称。
	 */
	@ApiField("district_name")
	private String districtName;

	/**
	 * true 表示门店档案中有营业执照号。
	 */
	@ApiField("has_legal_cert_no")
	private Boolean hasLegalCertNo;

	/**
	 * true 表示门店档案有门头照。
	 */
	@ApiField("has_out_door_pic")
	private Boolean hasOutDoorPic;

	/**
	 * 门店位置的纬度，单位为度。
	 */
	@ApiField("latitude")
	private String latitude;

	/**
	 * 门店位置的经度，单位为度。
	 */
	@ApiField("longitude")
	private String longitude;

	/**
	 * 返回门店一、二级经营类目的编码和名称。
	 */
	@ApiListField("mcc_list")
	@ApiField("ec_mcc_info")
	private List<EcMccInfo> mccList;

	/**
	 * 门店档案中的门头照图片地址。
	 */
	@ApiField("outdoor_img_url")
	private String outdoorImgUrl;

	/**
	 * 门店档案中的联系电话。
	 */
	@ApiField("phone")
	private String phone;

	/**
	 * 门店所在省级行政区编码。
	 */
	@ApiField("province_id")
	private String provinceId;

	/**
	 * 门店所在省级行政区名称。
	 */
	@ApiField("province_name")
	private String provinceName;

	/**
	 * true 表示工商登记状态为存续（在营、开业、在册），其余情况返回 false。
	 */
	@ApiField("registration_active")
	private Boolean registrationActive;

	/**
	 * 门店档案中记录的详细地址。
	 */
	@ApiField("shop_address")
	private String shopAddress;

	/**
	 * 门店档案中记录的别名。
	 */
	@ApiField("shop_alias")
	private String shopAlias;

	/**
	 * 企业码门店的唯一标识，以字符串返回。
	 */
	@ApiField("shop_id")
	private String shopId;

	/**
	 * 企业码门店名称。
	 */
	@ApiField("shop_name")
	private String shopName;

	/**
	 * 门店场景类型。`MEAL` 为餐饮门店，`HOSPITAL` 为理赔医院。
	 */
	@ApiField("shop_type")
	private String shopType;

	public String getAccuracyLevel() {
		return this.accuracyLevel;
	}
	public void setAccuracyLevel(String accuracyLevel) {
		this.accuracyLevel = accuracyLevel;
	}

	public String getBusinessDuration() {
		return this.businessDuration;
	}
	public void setBusinessDuration(String businessDuration) {
		this.businessDuration = businessDuration;
	}

	public String getCityId() {
		return this.cityId;
	}
	public void setCityId(String cityId) {
		this.cityId = cityId;
	}

	public String getCityName() {
		return this.cityName;
	}
	public void setCityName(String cityName) {
		this.cityName = cityName;
	}

	public String getDistrictId() {
		return this.districtId;
	}
	public void setDistrictId(String districtId) {
		this.districtId = districtId;
	}

	public String getDistrictName() {
		return this.districtName;
	}
	public void setDistrictName(String districtName) {
		this.districtName = districtName;
	}

	public Boolean getHasLegalCertNo() {
		return this.hasLegalCertNo;
	}
	public void setHasLegalCertNo(Boolean hasLegalCertNo) {
		this.hasLegalCertNo = hasLegalCertNo;
	}

	public Boolean getHasOutDoorPic() {
		return this.hasOutDoorPic;
	}
	public void setHasOutDoorPic(Boolean hasOutDoorPic) {
		this.hasOutDoorPic = hasOutDoorPic;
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

	public List<EcMccInfo> getMccList() {
		return this.mccList;
	}
	public void setMccList(List<EcMccInfo> mccList) {
		this.mccList = mccList;
	}

	public String getOutdoorImgUrl() {
		return this.outdoorImgUrl;
	}
	public void setOutdoorImgUrl(String outdoorImgUrl) {
		this.outdoorImgUrl = outdoorImgUrl;
	}

	public String getPhone() {
		return this.phone;
	}
	public void setPhone(String phone) {
		this.phone = phone;
	}

	public String getProvinceId() {
		return this.provinceId;
	}
	public void setProvinceId(String provinceId) {
		this.provinceId = provinceId;
	}

	public String getProvinceName() {
		return this.provinceName;
	}
	public void setProvinceName(String provinceName) {
		this.provinceName = provinceName;
	}

	public Boolean getRegistrationActive() {
		return this.registrationActive;
	}
	public void setRegistrationActive(Boolean registrationActive) {
		this.registrationActive = registrationActive;
	}

	public String getShopAddress() {
		return this.shopAddress;
	}
	public void setShopAddress(String shopAddress) {
		this.shopAddress = shopAddress;
	}

	public String getShopAlias() {
		return this.shopAlias;
	}
	public void setShopAlias(String shopAlias) {
		this.shopAlias = shopAlias;
	}

	public String getShopId() {
		return this.shopId;
	}
	public void setShopId(String shopId) {
		this.shopId = shopId;
	}

	public String getShopName() {
		return this.shopName;
	}
	public void setShopName(String shopName) {
		this.shopName = shopName;
	}

	public String getShopType() {
		return this.shopType;
	}
	public void setShopType(String shopType) {
		this.shopType = shopType;
	}

}

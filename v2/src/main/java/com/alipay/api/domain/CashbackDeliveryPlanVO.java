package com.alipay.api.domain;

import java.util.Date;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * null
 *
 * @author auto create
 * @since 1.0, 2026-11-06 16:56:31
 */
public class CashbackDeliveryPlanVO extends AlipayObject {

	private static final long serialVersionUID = 6546533155994551693L;

	/**
	 * banner主图链接
	 */
	@ApiField("banner_image")
	private String bannerImage;

	/**
	 * 品牌banner展示名称
	 */
	@ApiField("banner_title")
	private String bannerTitle;

	/**
	 * 上刊点位/非上刊点位
	 */
	@ApiField("biz_position_type")
	private String bizPositionType;

	/**
	 * 品牌ID
	 */
	@ApiField("brand_id")
	private String brandId;

	/**
	 * 品牌logo链接
	 */
	@ApiField("brand_logo")
	private String brandLogo;

	/**
	 * 品牌名称
	 */
	@ApiField("brand_name")
	private String brandName;

	/**
	 * 行动按钮文案
	 */
	@ApiField("button_text")
	private String buttonText;

	/**
	 * 返现活动code
	 */
	@ApiField("campaign_code")
	private String campaignCode;

	/**
	 * 返现比例 0.1=10%
	 */
	@ApiField("cashback_rate")
	private String cashbackRate;

	/**
	 * 城市覆盖列表
	 */
	@ApiField("city_coverage_list")
	private String cityCoverageList;

	/**
	 * 城市覆盖类型
	 */
	@ApiField("city_coverage_type")
	private String cityCoverageType;

	/**
	 * 数据配置源 触享同步/凯旋门
	 */
	@ApiField("config_source")
	private String configSource;

	/**
	 * 数据状态
	 */
	@ApiField("config_status")
	private String configStatus;

	/**
	 * 副本审核ID
	 */
	@ApiField("copy_audit_id")
	private String copyAuditId;

	/**
	 * 人群覆盖类型
	 */
	@ApiField("crowd_coverage_type")
	private String crowdCoverageType;

	/**
	 * 覆盖人群ID
	 */
	@ApiField("crowd_package_id")
	private String crowdPackageId;

	/**
	 * 投放形式
	 */
	@ApiField("delivery_form")
	private String deliveryForm;

	/**
	 * 投放类型
	 */
	@ApiField("delivery_type")
	private String deliveryType;

	/**
	 * 结束时间
	 */
	@ApiField("end_time")
	private Date endTime;

	/**
	 * 疲劳度配置
	 */
	@ApiField("fatigue_control_config")
	private String fatigueControlConfig;

	/**
	 * 资金预算配置信息
	 */
	@ApiField("fund_config")
	private String fundConfig;

	/**
	 * 我的好礼权益描述
	 */
	@ApiField("gift_desc")
	private String giftDesc;

	/**
	 * 创建时间
	 */
	@ApiField("gmt_create")
	private Date gmtCreate;

	/**
	 * 修改时间
	 */
	@ApiField("gmt_modified")
	private Date gmtModified;

	/**
	 * 投放计划ID
	 */
	@ApiField("id")
	private String id;

	/**
	 * 外部业务 ID，即触享计划 ID
	 */
	@ApiField("out_biz_id")
	private String outBizId;

	/**
	 * 跳转链接
	 */
	@ApiField("out_link")
	private String outLink;

	/**
	 * 跳转链接类型
	 */
	@ApiField("out_link_type")
	private String outLinkType;

	/**
	 * 投放计划名称
	 */
	@ApiField("plan_name")
	private String planName;

	/**
	 * banner优先级，数字越大优先级越高
	 */
	@ApiField("priority")
	private Long priority;

	/**
	 * 开始时间
	 */
	@ApiField("start_time")
	private Date startTime;

	/**
	 * 子状态
	 */
	@ApiField("sub_status")
	private String subStatus;

	/**
	 * 白名单验证名单，逗号分隔
	 */
	@ApiField("white_list_user")
	private String whiteListUser;

	/**
	 * 无界计划ID
	 */
	@ApiField("wujie_plan_id")
	private String wujiePlanId;

	public String getBannerImage() {
		return this.bannerImage;
	}
	public void setBannerImage(String bannerImage) {
		this.bannerImage = bannerImage;
	}

	public String getBannerTitle() {
		return this.bannerTitle;
	}
	public void setBannerTitle(String bannerTitle) {
		this.bannerTitle = bannerTitle;
	}

	public String getBizPositionType() {
		return this.bizPositionType;
	}
	public void setBizPositionType(String bizPositionType) {
		this.bizPositionType = bizPositionType;
	}

	public String getBrandId() {
		return this.brandId;
	}
	public void setBrandId(String brandId) {
		this.brandId = brandId;
	}

	public String getBrandLogo() {
		return this.brandLogo;
	}
	public void setBrandLogo(String brandLogo) {
		this.brandLogo = brandLogo;
	}

	public String getBrandName() {
		return this.brandName;
	}
	public void setBrandName(String brandName) {
		this.brandName = brandName;
	}

	public String getButtonText() {
		return this.buttonText;
	}
	public void setButtonText(String buttonText) {
		this.buttonText = buttonText;
	}

	public String getCampaignCode() {
		return this.campaignCode;
	}
	public void setCampaignCode(String campaignCode) {
		this.campaignCode = campaignCode;
	}

	public String getCashbackRate() {
		return this.cashbackRate;
	}
	public void setCashbackRate(String cashbackRate) {
		this.cashbackRate = cashbackRate;
	}

	public String getCityCoverageList() {
		return this.cityCoverageList;
	}
	public void setCityCoverageList(String cityCoverageList) {
		this.cityCoverageList = cityCoverageList;
	}

	public String getCityCoverageType() {
		return this.cityCoverageType;
	}
	public void setCityCoverageType(String cityCoverageType) {
		this.cityCoverageType = cityCoverageType;
	}

	public String getConfigSource() {
		return this.configSource;
	}
	public void setConfigSource(String configSource) {
		this.configSource = configSource;
	}

	public String getConfigStatus() {
		return this.configStatus;
	}
	public void setConfigStatus(String configStatus) {
		this.configStatus = configStatus;
	}

	public String getCopyAuditId() {
		return this.copyAuditId;
	}
	public void setCopyAuditId(String copyAuditId) {
		this.copyAuditId = copyAuditId;
	}

	public String getCrowdCoverageType() {
		return this.crowdCoverageType;
	}
	public void setCrowdCoverageType(String crowdCoverageType) {
		this.crowdCoverageType = crowdCoverageType;
	}

	public String getCrowdPackageId() {
		return this.crowdPackageId;
	}
	public void setCrowdPackageId(String crowdPackageId) {
		this.crowdPackageId = crowdPackageId;
	}

	public String getDeliveryForm() {
		return this.deliveryForm;
	}
	public void setDeliveryForm(String deliveryForm) {
		this.deliveryForm = deliveryForm;
	}

	public String getDeliveryType() {
		return this.deliveryType;
	}
	public void setDeliveryType(String deliveryType) {
		this.deliveryType = deliveryType;
	}

	public Date getEndTime() {
		return this.endTime;
	}
	public void setEndTime(Date endTime) {
		this.endTime = endTime;
	}

	public String getFatigueControlConfig() {
		return this.fatigueControlConfig;
	}
	public void setFatigueControlConfig(String fatigueControlConfig) {
		this.fatigueControlConfig = fatigueControlConfig;
	}

	public String getFundConfig() {
		return this.fundConfig;
	}
	public void setFundConfig(String fundConfig) {
		this.fundConfig = fundConfig;
	}

	public String getGiftDesc() {
		return this.giftDesc;
	}
	public void setGiftDesc(String giftDesc) {
		this.giftDesc = giftDesc;
	}

	public Date getGmtCreate() {
		return this.gmtCreate;
	}
	public void setGmtCreate(Date gmtCreate) {
		this.gmtCreate = gmtCreate;
	}

	public Date getGmtModified() {
		return this.gmtModified;
	}
	public void setGmtModified(Date gmtModified) {
		this.gmtModified = gmtModified;
	}

	public String getId() {
		return this.id;
	}
	public void setId(String id) {
		this.id = id;
	}

	public String getOutBizId() {
		return this.outBizId;
	}
	public void setOutBizId(String outBizId) {
		this.outBizId = outBizId;
	}

	public String getOutLink() {
		return this.outLink;
	}
	public void setOutLink(String outLink) {
		this.outLink = outLink;
	}

	public String getOutLinkType() {
		return this.outLinkType;
	}
	public void setOutLinkType(String outLinkType) {
		this.outLinkType = outLinkType;
	}

	public String getPlanName() {
		return this.planName;
	}
	public void setPlanName(String planName) {
		this.planName = planName;
	}

	public Long getPriority() {
		return this.priority;
	}
	public void setPriority(Long priority) {
		this.priority = priority;
	}

	public Date getStartTime() {
		return this.startTime;
	}
	public void setStartTime(Date startTime) {
		this.startTime = startTime;
	}

	public String getSubStatus() {
		return this.subStatus;
	}
	public void setSubStatus(String subStatus) {
		this.subStatus = subStatus;
	}

	public String getWhiteListUser() {
		return this.whiteListUser;
	}
	public void setWhiteListUser(String whiteListUser) {
		this.whiteListUser = whiteListUser;
	}

	public String getWujiePlanId() {
		return this.wujiePlanId;
	}
	public void setWujiePlanId(String wujiePlanId) {
		this.wujiePlanId = wujiePlanId;
	}

}

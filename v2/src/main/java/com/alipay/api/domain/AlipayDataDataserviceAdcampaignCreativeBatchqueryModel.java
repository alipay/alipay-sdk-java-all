package com.alipay.api.domain;

import java.util.List;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;

/**
 * 查询创意列表
 *
 * @author auto create
 * @since 1.0, 2026-11-12 22:27:13
 */
public class AlipayDataDataserviceAdcampaignCreativeBatchqueryModel extends AlipayObject {

	private static final long serialVersionUID = 1478919859891634125L;

	/**
	 * 创意状态
	 */
	@ApiListField("creative_status_list")
	@ApiField("string")
	private List<String> creativeStatusList;

	/**
	 * 当前页 最小值1
	 */
	@ApiField("current")
	private Long current;

	/**
	 * 按投放模式筛选：手动模式/自动模式，不传查全部
	 */
	@ApiField("delivery_mode")
	private String deliveryMode;

	/**
	 * 一级营销目标code（如要查询当前场景下所有数据，入参为‘ALL’字段）
	 */
	@ApiField("first_market_target_code")
	private String firstMarketTargetCode;

	/**
	 * 单元id
	 */
	@ApiField("group_id")
	private Long groupId;

	/**
	 * 二级营销目标code
	 */
	@ApiField("market_target_code")
	private String marketTargetCode;

	/**
	 * 修改结束时间，用于通过修改时间筛选
	 */
	@ApiField("modify_end_time")
	private String modifyEndTime;

	/**
	 * 修改开始时间，用于通过修改时间筛选
	 */
	@ApiField("modify_start_time")
	private String modifyStartTime;

	/**
	 * 每页数量[1,100]闭区间单页最大值限制
	 */
	@ApiField("page_size")
	private String pageSize;

	/**
	 * 计划id
	 */
	@ApiField("plan_id")
	private Long planId;

	/**
	 * 商家tag
	 */
	@ApiField("principal_tag")
	private String principalTag;

	/**
	 * 场景code
	 */
	@ApiField("scene_code")
	private String sceneCode;

	/**
	 * 搜索关键词(支持创意id/名称模糊搜索)
	 */
	@ApiField("search_keywords")
	private String searchKeywords;

	public List<String> getCreativeStatusList() {
		return this.creativeStatusList;
	}
	public void setCreativeStatusList(List<String> creativeStatusList) {
		this.creativeStatusList = creativeStatusList;
	}

	public Long getCurrent() {
		return this.current;
	}
	public void setCurrent(Long current) {
		this.current = current;
	}

	public String getDeliveryMode() {
		return this.deliveryMode;
	}
	public void setDeliveryMode(String deliveryMode) {
		this.deliveryMode = deliveryMode;
	}

	public String getFirstMarketTargetCode() {
		return this.firstMarketTargetCode;
	}
	public void setFirstMarketTargetCode(String firstMarketTargetCode) {
		this.firstMarketTargetCode = firstMarketTargetCode;
	}

	public Long getGroupId() {
		return this.groupId;
	}
	public void setGroupId(Long groupId) {
		this.groupId = groupId;
	}

	public String getMarketTargetCode() {
		return this.marketTargetCode;
	}
	public void setMarketTargetCode(String marketTargetCode) {
		this.marketTargetCode = marketTargetCode;
	}

	public String getModifyEndTime() {
		return this.modifyEndTime;
	}
	public void setModifyEndTime(String modifyEndTime) {
		this.modifyEndTime = modifyEndTime;
	}

	public String getModifyStartTime() {
		return this.modifyStartTime;
	}
	public void setModifyStartTime(String modifyStartTime) {
		this.modifyStartTime = modifyStartTime;
	}

	public String getPageSize() {
		return this.pageSize;
	}
	public void setPageSize(String pageSize) {
		this.pageSize = pageSize;
	}

	public Long getPlanId() {
		return this.planId;
	}
	public void setPlanId(Long planId) {
		this.planId = planId;
	}

	public String getPrincipalTag() {
		return this.principalTag;
	}
	public void setPrincipalTag(String principalTag) {
		this.principalTag = principalTag;
	}

	public String getSceneCode() {
		return this.sceneCode;
	}
	public void setSceneCode(String sceneCode) {
		this.sceneCode = sceneCode;
	}

	public String getSearchKeywords() {
		return this.searchKeywords;
	}
	public void setSearchKeywords(String searchKeywords) {
		this.searchKeywords = searchKeywords;
	}

}

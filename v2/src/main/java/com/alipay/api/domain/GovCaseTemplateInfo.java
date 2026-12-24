package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 模版信息
 *
 * @author auto create
 * @since 1.0, 2026-12-17 14:48:05
 */
public class GovCaseTemplateInfo extends AlipayObject {

	private static final long serialVersionUID = 4424639658922559178L;

	/**
	 * 事项名称，填充 ${item_name}；同时用于平台展示与落库
	 */
	@ApiField("item_name")
	private String itemName;

	/**
	 * 提醒内容，填充 ${note}；待补齐/预审驳回/特别程序/待缴费必传，其余不传填默认文案
	 */
	@ApiField("note")
	private String note;

	/**
	 * 审批机构名称，填充 ${org_name}；不传平台按 institution_code 查机构配置
	 */
	@ApiField("org_name")
	private String orgName;

	/**
	 * 办件状态描述，填充 ${status_desc}；不传平台按 (main_status,sub_status) 映射
	 */
	@ApiField("status_desc")
	private String statusDesc;

	/**
	 * 承接页地址，填充 ${targetPageUrl}；消息点击后跳转的机构落地页，须定位到具体办件（5 类承接页：办件详情/补正材料/缴费办理/办理结果/服务评价）
	 */
	@ApiField("target_page_url")
	private String targetPageUrl;

	public String getItemName() {
		return this.itemName;
	}
	public void setItemName(String itemName) {
		this.itemName = itemName;
	}

	public String getNote() {
		return this.note;
	}
	public void setNote(String note) {
		this.note = note;
	}

	public String getOrgName() {
		return this.orgName;
	}
	public void setOrgName(String orgName) {
		this.orgName = orgName;
	}

	public String getStatusDesc() {
		return this.statusDesc;
	}
	public void setStatusDesc(String statusDesc) {
		this.statusDesc = statusDesc;
	}

	public String getTargetPageUrl() {
		return this.targetPageUrl;
	}
	public void setTargetPageUrl(String targetPageUrl) {
		this.targetPageUrl = targetPageUrl;
	}

}

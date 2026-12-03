package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 分众返现人群名单维护
 *
 * @author auto create
 * @since 1.0, 2026-11-06 16:55:49
 */
public class AlipayCommerceRetailCashbackcrowdSyncModel extends AlipayObject {

	private static final long serialVersionUID = 5889513687818854238L;

	/**
	 * 图灵ID
	 */
	@ApiField("group_id")
	private String groupId;

	/**
	 * open_id
	 */
	@ApiField("open_id")
	private String openId;

	/**
	 * 新增/移除
	 */
	@ApiField("operate_type")
	private String operateType;

	/**
	 * user_id
	 */
	@ApiField("user_id")
	private String userId;

	public String getGroupId() {
		return this.groupId;
	}
	public void setGroupId(String groupId) {
		this.groupId = groupId;
	}

	public String getOpenId() {
		return this.openId;
	}
	public void setOpenId(String openId) {
		this.openId = openId;
	}

	public String getOperateType() {
		return this.operateType;
	}
	public void setOperateType(String operateType) {
		this.operateType = operateType;
	}

	public String getUserId() {
		return this.userId;
	}
	public void setUserId(String userId) {
		this.userId = userId;
	}

}

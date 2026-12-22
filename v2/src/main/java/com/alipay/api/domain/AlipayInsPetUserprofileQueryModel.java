package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 根据userId和petId查询宠物档案信息
 *
 * @author auto create
 * @since 1.0, 2026-12-18 17:41:57
 */
public class AlipayInsPetUserprofileQueryModel extends AlipayObject {

	private static final long serialVersionUID = 8129427382462328899L;

	/**
	 * 用户id
	 */
	@ApiField("open_id")
	private String openId;

	/**
	 * 档案id，建档接口返回
	 */
	@ApiField("pet_id")
	private String petId;

	/**
	 * 用户id
	 */
	@ApiField("user_id")
	private String userId;

	public String getOpenId() {
		return this.openId;
	}
	public void setOpenId(String openId) {
		this.openId = openId;
	}

	public String getPetId() {
		return this.petId;
	}
	public void setPetId(String petId) {
		this.petId = petId;
	}

	public String getUserId() {
		return this.userId;
	}
	public void setUserId(String userId) {
		this.userId = userId;
	}

}

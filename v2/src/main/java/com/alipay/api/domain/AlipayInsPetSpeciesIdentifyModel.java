package com.alipay.api.domain;

import java.util.List;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;

/**
 * 宠物用户档案品种识别
 *
 * @author auto create
 * @since 1.0, 2026-12-18 17:41:58
 */
public class AlipayInsPetSpeciesIdentifyModel extends AlipayObject {

	private static final long serialVersionUID = 2341646715696147349L;

	/**
	 * 用户id
	 */
	@ApiField("open_id")
	private String openId;

	/**
	 * null
	 */
	@ApiListField("pet_pic_list")
	@ApiField("ins_pet_pic_data_req")
	private List<InsPetPicDataReq> petPicList;

	/**
	 * 猫狗大类
	 */
	@ApiField("pet_type")
	private String petType;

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

	public List<InsPetPicDataReq> getPetPicList() {
		return this.petPicList;
	}
	public void setPetPicList(List<InsPetPicDataReq> petPicList) {
		this.petPicList = petPicList;
	}

	public String getPetType() {
		return this.petType;
	}
	public void setPetType(String petType) {
		this.petType = petType;
	}

	public String getUserId() {
		return this.userId;
	}
	public void setUserId(String userId) {
		this.userId = userId;
	}

}

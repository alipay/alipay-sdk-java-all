package com.alipay.api.domain;

import java.util.List;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;

/**
 * null
 *
 * @author auto create
 * @since 1.0, 2026-12-18 17:48:06
 */
public class InsPetProfile extends AlipayObject {

	private static final long serialVersionUID = 5238629739116158988L;

	/**
	 * 宠物档案id
	 */
	@ApiField("pet_id")
	private String petId;

	/**
	 * 宠物昵称
	 */
	@ApiField("pet_nick")
	private String petNick;

	/**
	 * null
	 */
	@ApiListField("pet_pic_list")
	@ApiField("ins_pet_pic_data_rsp")
	private List<InsPetPicDataRsp> petPicList;

	public String getPetId() {
		return this.petId;
	}
	public void setPetId(String petId) {
		this.petId = petId;
	}

	public String getPetNick() {
		return this.petNick;
	}
	public void setPetNick(String petNick) {
		this.petNick = petNick;
	}

	public List<InsPetPicDataRsp> getPetPicList() {
		return this.petPicList;
	}
	public void setPetPicList(List<InsPetPicDataRsp> petPicList) {
		this.petPicList = petPicList;
	}

}

package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.ins.pet.userprofile.create response.
 * 
 * @author auto create
 * @since 1.0, 2026-12-18 17:41:56
 */
public class AlipayInsPetUserprofileCreateResponse extends AlipayResponse {

	private static final long serialVersionUID = 7633181891184897868L;

	/** 
	 * 宠物身份证号
	 */
	@ApiField("identify_id")
	private String identifyId;

	/** 
	 * 创建成功的宠物唯一标识
	 */
	@ApiField("pet_id")
	private String petId;

	public void setIdentifyId(String identifyId) {
		this.identifyId = identifyId;
	}
	public String getIdentifyId( ) {
		return this.identifyId;
	}

	public void setPetId(String petId) {
		this.petId = petId;
	}
	public String getPetId( ) {
		return this.petId;
	}

}

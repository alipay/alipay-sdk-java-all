package com.alipay.api.domain;

import java.util.List;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;

/**
 * 宠物用户档案建档接口
 *
 * @author auto create
 * @since 1.0, 2026-12-18 17:41:56
 */
public class AlipayInsPetUserprofileCreateModel extends AlipayObject {

	private static final long serialVersionUID = 6465948236222137748L;

	/**
	 * 用户id
	 */
	@ApiField("open_id")
	private String openId;

	/**
	 * 本次建档请求的唯一标识
	 */
	@ApiField("out_biz_no")
	private String outBizNo;

	/**
	 * 宠物生日
	 */
	@ApiField("pet_birthday")
	private String petBirthday;

	/**
	 * 宠物性别
	 */
	@ApiField("pet_gender")
	private String petGender;

	/**
	 * 宠物昵称
	 */
	@ApiField("pet_nick")
	private String petNick;

	/**
	 * 宠物绝育状态
	 */
	@ApiField("pet_no_baby")
	private String petNoBaby;

	/**
	 * null
	 */
	@ApiListField("pet_pic_list")
	@ApiField("ins_pet_pic_data_req")
	private List<InsPetPicDataReq> petPicList;

	/**
	 * 宠物品种名称,从品种识别接口获取
	 */
	@ApiField("pet_species")
	private String petSpecies;

	/**
	 * 宠物品种code,从品种识别接口获取
	 */
	@ApiField("pet_species_code")
	private String petSpeciesCode;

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

	public String getOutBizNo() {
		return this.outBizNo;
	}
	public void setOutBizNo(String outBizNo) {
		this.outBizNo = outBizNo;
	}

	public String getPetBirthday() {
		return this.petBirthday;
	}
	public void setPetBirthday(String petBirthday) {
		this.petBirthday = petBirthday;
	}

	public String getPetGender() {
		return this.petGender;
	}
	public void setPetGender(String petGender) {
		this.petGender = petGender;
	}

	public String getPetNick() {
		return this.petNick;
	}
	public void setPetNick(String petNick) {
		this.petNick = petNick;
	}

	public String getPetNoBaby() {
		return this.petNoBaby;
	}
	public void setPetNoBaby(String petNoBaby) {
		this.petNoBaby = petNoBaby;
	}

	public List<InsPetPicDataReq> getPetPicList() {
		return this.petPicList;
	}
	public void setPetPicList(List<InsPetPicDataReq> petPicList) {
		this.petPicList = petPicList;
	}

	public String getPetSpecies() {
		return this.petSpecies;
	}
	public void setPetSpecies(String petSpecies) {
		this.petSpecies = petSpecies;
	}

	public String getPetSpeciesCode() {
		return this.petSpeciesCode;
	}
	public void setPetSpeciesCode(String petSpeciesCode) {
		this.petSpeciesCode = petSpeciesCode;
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

package com.alipay.api.response;

import java.util.List;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;
import com.alipay.api.domain.InsPetPicDataRsp;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.ins.pet.userprofile.query response.
 * 
 * @author auto create
 * @since 1.0, 2026-12-18 17:41:57
 */
public class AlipayInsPetUserprofileQueryResponse extends AlipayResponse {

	private static final long serialVersionUID = 7688736515677452459L;

	/** 
	 * 宠物身份证号
	 */
	@ApiField("identify_id")
	private String identifyId;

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
	@ApiField("ins_pet_pic_data_rsp")
	private List<InsPetPicDataRsp> petPicList;

	/** 
	 * 宠物品种名称
	 */
	@ApiField("pet_species")
	private String petSpecies;

	/** 
	 * 宠物品种code
	 */
	@ApiField("pet_species_code")
	private String petSpeciesCode;

	/** 
	 * 宠物猫狗大类
	 */
	@ApiField("pet_type")
	private String petType;

	public void setIdentifyId(String identifyId) {
		this.identifyId = identifyId;
	}
	public String getIdentifyId( ) {
		return this.identifyId;
	}

	public void setPetBirthday(String petBirthday) {
		this.petBirthday = petBirthday;
	}
	public String getPetBirthday( ) {
		return this.petBirthday;
	}

	public void setPetGender(String petGender) {
		this.petGender = petGender;
	}
	public String getPetGender( ) {
		return this.petGender;
	}

	public void setPetNick(String petNick) {
		this.petNick = petNick;
	}
	public String getPetNick( ) {
		return this.petNick;
	}

	public void setPetNoBaby(String petNoBaby) {
		this.petNoBaby = petNoBaby;
	}
	public String getPetNoBaby( ) {
		return this.petNoBaby;
	}

	public void setPetPicList(List<InsPetPicDataRsp> petPicList) {
		this.petPicList = petPicList;
	}
	public List<InsPetPicDataRsp> getPetPicList( ) {
		return this.petPicList;
	}

	public void setPetSpecies(String petSpecies) {
		this.petSpecies = petSpecies;
	}
	public String getPetSpecies( ) {
		return this.petSpecies;
	}

	public void setPetSpeciesCode(String petSpeciesCode) {
		this.petSpeciesCode = petSpeciesCode;
	}
	public String getPetSpeciesCode( ) {
		return this.petSpeciesCode;
	}

	public void setPetType(String petType) {
		this.petType = petType;
	}
	public String getPetType( ) {
		return this.petType;
	}

}

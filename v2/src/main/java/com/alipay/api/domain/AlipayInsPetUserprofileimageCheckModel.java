package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 宠物用户档案照片合格性校验
 *
 * @author auto create
 * @since 1.0, 2026-12-18 17:41:58
 */
public class AlipayInsPetUserprofileimageCheckModel extends AlipayObject {

	private static final long serialVersionUID = 8389796245453399292L;

	/**
	 * 用户id
	 */
	@ApiField("open_id")
	private String openId;

	/**
	 * 待校验的照片
	 */
	@ApiField("pet_pic")
	private InsPetPicDataReq petPic;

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

	public InsPetPicDataReq getPetPic() {
		return this.petPic;
	}
	public void setPetPic(InsPetPicDataReq petPic) {
		this.petPic = petPic;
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

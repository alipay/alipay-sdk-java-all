package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 挂号按钮弹窗信息；对应代码 RegisterButtonPopInfoModel，用于原挂号OpenAPI私有强引用。
 *
 * @author auto create
 * @since 1.0, 2026-11-20 18:44:51
 */
public class MedicalRegisterButtonPopInfo extends AlipayObject {

	private static final long serialVersionUID = 7227686394313521311L;

	/**
	 * 取消按钮文本
	 */
	@ApiField("cancel_button_text")
	private String cancelButtonText;

	/**
	 * 确认按钮文本
	 */
	@ApiField("confirm_button_text")
	private String confirmButtonText;

	/**
	 * 内容
	 */
	@ApiField("content")
	private String content;

	/**
	 * 医院电话
	 */
	@ApiField("hospital_phone")
	private String hospitalPhone;

	/**
	 * 位置
	 */
	@ApiField("position")
	private String position;

	/**
	 * 标题
	 */
	@ApiField("title")
	private String title;

	public String getCancelButtonText() {
		return this.cancelButtonText;
	}
	public void setCancelButtonText(String cancelButtonText) {
		this.cancelButtonText = cancelButtonText;
	}

	public String getConfirmButtonText() {
		return this.confirmButtonText;
	}
	public void setConfirmButtonText(String confirmButtonText) {
		this.confirmButtonText = confirmButtonText;
	}

	public String getContent() {
		return this.content;
	}
	public void setContent(String content) {
		this.content = content;
	}

	public String getHospitalPhone() {
		return this.hospitalPhone;
	}
	public void setHospitalPhone(String hospitalPhone) {
		this.hospitalPhone = hospitalPhone;
	}

	public String getPosition() {
		return this.position;
	}
	public void setPosition(String position) {
		this.position = position;
	}

	public String getTitle() {
		return this.title;
	}
	public void setTitle(String title) {
		this.title = title;
	}

}

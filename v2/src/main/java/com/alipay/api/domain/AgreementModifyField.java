package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * null
 *
 * @author auto create
 * @since 1.0, 2026-12-11 16:53:03
 */
public class AgreementModifyField extends AlipayObject {

	private static final long serialVersionUID = 5595617798826766511L;

	/**
	 * 本次要订正的协议扩展字段路径。仅允许提交支付宝按当前商户、授权产品和签约场景开通的具体字段路径。路径以 extinfo. 开头，每一级均按约定的实际字段名填写，区分大小写。
	 */
	@ApiField("field_code")
	private String fieldCode;

	/**
	 * 商户提交的目标字符串，可为空字符串。
	 */
	@ApiField("value")
	private String value;

	public String getFieldCode() {
		return this.fieldCode;
	}
	public void setFieldCode(String fieldCode) {
		this.fieldCode = fieldCode;
	}

	public String getValue() {
		return this.value;
	}
	public void setValue(String value) {
		this.value = value;
	}

}

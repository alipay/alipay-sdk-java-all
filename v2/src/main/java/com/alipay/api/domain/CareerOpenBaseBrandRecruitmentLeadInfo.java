package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 品牌招聘专场报名信息属性，包含属性标识、字符串形式的属性值和属性类型。
 *
 * @author auto create
 * @since 1.0, 2026-12-10 14:29:39
 */
public class CareerOpenBaseBrandRecruitmentLeadInfo extends AlipayObject {

	private static final long serialVersionUID = 7676373897597264498L;

	/**
	 * 报名信息的属性标识，如user_name、mobile、gender、birthdate；其他属性按活动字段清单约定。
	 */
	@ApiField("field_key")
	private String fieldKey;

	/**
	 * 报名属性值的类型：string字符串、boolean布尔、number数字、array数组、object对象。
	 */
	@ApiField("field_type")
	private String fieldType;

	/**
	 * 报名属性对应的值，以字符串传递，属性含义由field_key确定，值的类型由field_type标识。
	 */
	@ApiField("field_value")
	private String fieldValue;

	public String getFieldKey() {
		return this.fieldKey;
	}
	public void setFieldKey(String fieldKey) {
		this.fieldKey = fieldKey;
	}

	public String getFieldType() {
		return this.fieldType;
	}
	public void setFieldType(String fieldType) {
		this.fieldType = fieldType;
	}

	public String getFieldValue() {
		return this.fieldValue;
	}
	public void setFieldValue(String fieldValue) {
		this.fieldValue = fieldValue;
	}

}

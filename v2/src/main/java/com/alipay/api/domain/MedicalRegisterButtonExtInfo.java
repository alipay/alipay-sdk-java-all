package com.alipay.api.domain;

import java.util.List;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;

/**
 * 挂号按钮扩展信息，包含联系电话列表；对应代码 RegisterButtonExtInfoModel，用于原挂号OpenAPI私有强引用。
 *
 * @author auto create
 * @since 1.0, 2026-11-20 18:44:51
 */
public class MedicalRegisterButtonExtInfo extends AlipayObject {

	private static final long serialVersionUID = 6198818936656487355L;

	/**
	 * 医院联系电话列表，每项为一个电话号码字符串。
	 */
	@ApiListField("phone_number")
	@ApiField("string")
	private List<String> phoneNumber;

	public List<String> getPhoneNumber() {
		return this.phoneNumber;
	}
	public void setPhoneNumber(List<String> phoneNumber) {
		this.phoneNumber = phoneNumber;
	}

}

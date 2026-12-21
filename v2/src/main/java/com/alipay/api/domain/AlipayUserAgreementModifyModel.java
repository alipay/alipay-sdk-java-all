package com.alipay.api.domain;

import java.util.List;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;

/**
 * 支付宝代扣协议扩展信息修改接口
 *
 * @author auto create
 * @since 1.0, 2026-12-11 16:53:03
 */
public class AlipayUserAgreementModifyModel extends AlipayObject {

	private static final long serialVersionUID = 2534959517374466279L;

	/**
	 * 待订正的支付宝代扣协议号，可从签约成功返回结果或 alipay.user.agreement.query 的 agreement_no 获取。
	 */
	@ApiField("agreement_no")
	private String agreementNo;

	/**
	 * null
	 */
	@ApiListField("modify")
	@ApiField("agreement_modify_field")
	private List<AgreementModifyField> modify;

	public String getAgreementNo() {
		return this.agreementNo;
	}
	public void setAgreementNo(String agreementNo) {
		this.agreementNo = agreementNo;
	}

	public List<AgreementModifyField> getModify() {
		return this.modify;
	}
	public void setModify(List<AgreementModifyField> modify) {
		this.modify = modify;
	}

}

package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * null
 *
 * @author auto create
 * @since 1.0, 2026-12-07 10:33:03
 */
public class CareerOpenBaseInvitationDetail extends AlipayObject {

	private static final long serialVersionUID = 5597332738456642822L;

	/**
	 * SM4加密后的手机号密文</br>
注意：接入前请联系平台对接人获取应用对应的 SM4 密钥。将手机号按SM4/CBC/PKCS5Padding 加密，初始化向量（IV）使用 16 字节全零。将加密得到的原始密文字节做标准 Base64 编码后直接填入请求字段。
	 */
	@ApiField("encrypted_mobile")
	private String encryptedMobile;

	/**
	 * 外部业务单号，长度为1至64位，仅支持英文字母和数字；需要保持业务号的唯一性，相同 out_biz_no 重复提交会被拒绝，整批申请不予受理
	 */
	@ApiField("out_biz_no")
	private String outBizNo;

	/**
	 * 外部平台的岗位id，与appId联合定位岗位
	 */
	@ApiField("out_job_id")
	private String outJobId;

	public String getEncryptedMobile() {
		return this.encryptedMobile;
	}
	public void setEncryptedMobile(String encryptedMobile) {
		this.encryptedMobile = encryptedMobile;
	}

	public String getOutBizNo() {
		return this.outBizNo;
	}
	public void setOutBizNo(String outBizNo) {
		this.outBizNo = outBizNo;
	}

	public String getOutJobId() {
		return this.outJobId;
	}
	public void setOutJobId(String outJobId) {
		this.outJobId = outJobId;
	}

}

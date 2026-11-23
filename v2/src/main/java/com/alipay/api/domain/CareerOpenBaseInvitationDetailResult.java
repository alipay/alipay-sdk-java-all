package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * null
 *
 * @author auto create
 * @since 1.0, 2026-10-08 09:47:54
 */
public class CareerOpenBaseInvitationDetailResult extends AlipayObject {

	private static final long serialVersionUID = 8651756895547167813L;

	/**
	 * 业务描述信息
	 */
	@ApiField("desc_msg")
	private String descMsg;

	/**
	 * 业务明细执行状态（枚举值：已受理 PENDING、处理中 RUNNING、业务成功 SUCCESS、业务失败 FAILED）
	 */
	@ApiField("detail_status")
	private String detailStatus;

	/**
	 * 使用SM4算法加密后的手机号密文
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

	public String getDescMsg() {
		return this.descMsg;
	}
	public void setDescMsg(String descMsg) {
		this.descMsg = descMsg;
	}

	public String getDetailStatus() {
		return this.detailStatus;
	}
	public void setDetailStatus(String detailStatus) {
		this.detailStatus = detailStatus;
	}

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

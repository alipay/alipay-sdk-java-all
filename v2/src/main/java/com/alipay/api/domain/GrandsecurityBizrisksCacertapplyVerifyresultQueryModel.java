package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * CA签约查询核身结果
 *
 * @author auto create
 * @since 1.0, 2026-11-17 10:06:26
 */
public class GrandsecurityBizrisksCacertapplyVerifyresultQueryModel extends AlipayObject {

	private static final long serialVersionUID = 8641495847167734314L;

	/**
	 * 拓展参数
	 */
	@ApiField("ext_params")
	private String extParams;

	/**
	 * 用户号
	 */
	@ApiField("user_no")
	private String userNo;

	/**
	 * 初始化接口返回的核身唯一 ID
	 */
	@ApiField("verify_id")
	private String verifyId;

	public String getExtParams() {
		return this.extParams;
	}
	public void setExtParams(String extParams) {
		this.extParams = extParams;
	}

	public String getUserNo() {
		return this.userNo;
	}
	public void setUserNo(String userNo) {
		this.userNo = userNo;
	}

	public String getVerifyId() {
		return this.verifyId;
	}
	public void setVerifyId(String verifyId) {
		this.verifyId = verifyId;
	}

}

package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 收款方账户信息。
 *
 * @author auto create
 * @since 1.0, 2026-11-09 11:38:01
 */
public class SaasFundAccountInfo extends AlipayObject {

	private static final long serialVersionUID = 7871539249611321836L;

	/**
	 * 账户户名。
	 */
	@ApiField("account_name")
	private String accountName;

	/**
	 * 账户号
	 */
	@ApiField("account_no")
	private String accountNo;

	/**
	 * 机构名称。
	 */
	@ApiField("inst_name")
	private String instName;

	public String getAccountName() {
		return this.accountName;
	}
	public void setAccountName(String accountName) {
		this.accountName = accountName;
	}

	public String getAccountNo() {
		return this.accountNo;
	}
	public void setAccountNo(String accountNo) {
		this.accountNo = accountNo;
	}

	public String getInstName() {
		return this.instName;
	}
	public void setInstName(String instName) {
		this.instName = instName;
	}

}

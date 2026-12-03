package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * null
 *
 * @author auto create
 * @since 1.0, 2026-11-03 21:42:59
 */
public class BankLogOpenApiDTO extends AlipayObject {

	private static final long serialVersionUID = 8183382653724791411L;

	/**
	 * 本方银行户名
	 */
	@ApiField("account_name")
	private String accountName;

	/**
	 * 本方银行账号
	 */
	@ApiField("account_no")
	private String accountNo;

	/**
	 * 本方账号类型
	 */
	@ApiField("account_type")
	private String accountType;

	/**
	 * 交易后余额，单位美元，小数点2位
	 */
	@ApiField("balance")
	private String balance;

	/**
	 * 流水交易类型
	 */
	@ApiField("biz_type")
	private String bizType;

	/**
	 * 币种
	 */
	@ApiField("ccy")
	private String ccy;

	/**
	 * 金额精度
	 */
	@ApiField("cent_factor")
	private String centFactor;

	/**
	 * 收款金额，贷方金额，单位美元，小数点2位
	 */
	@ApiField("credit_amount")
	private String creditAmount;

	/**
	 * 业务操作发起方客户名称
	 */
	@ApiField("cust_name")
	private String custName;

	/**
	 * 付款金额，借方金额，单位美元，小数点2位
	 */
	@ApiField("debit_amount")
	private String debitAmount;

	/**
	 * 打标备注
	 */
	@ApiField("distinguish_memo")
	private String distinguishMemo;

	/**
	 * 打标结果
	 */
	@ApiField("distinguish_result")
	private String distinguishResult;

	/**
	 * 打标结果说明
	 */
	@ApiField("distinguish_result_msg")
	private String distinguishResultMsg;

	/**
	 * 打标类型
	 */
	@ApiField("distinguish_type")
	private String distinguishType;

	/**
	 * 收款单账号
	 */
	@ApiField("erecon_collect_receipt_no")
	private String ereconCollectReceiptNo;

	/**
	 * 内部账号
	 */
	@ApiField("erecon_inner_account_no")
	private String ereconInnerAccountNo;

	/**
	 * 业务类型编码
	 */
	@ApiField("fin_biz_code")
	private String finBizCode;

	/**
	 * 业务类型名称
	 */
	@ApiField("fin_biz_name")
	private String finBizName;

	/**
	 * 流水来源，财资或客资，默认财资
	 */
	@ApiField("fundlog_source")
	private String fundlogSource;

	/**
	 * 历史流水举证
	 */
	@ApiField("his_sta")
	private String hisSta;

	/**
	 * 流水ID
	 */
	@ApiField("id")
	private String id;

	/**
	 * 财务机构ID
	 */
	@ApiField("inst_id")
	private String instId;

	/**
	 * 本方开户行
	 */
	@ApiField("inst_name")
	private String instName;

	/**
	 * 银行流水号
	 */
	@ApiField("inst_serial_no")
	private String instSerialNo;

	/**
	 * 是否云OU
	 */
	@ApiField("is_fev_fc_ou")
	private String isFevFcOu;

	/**
	 * 机构账单与客资账单的关联号
	 */
	@ApiField("link_no")
	private String linkNo;

	/**
	 * 机构账单与客资账单的状态
	 */
	@ApiField("link_status")
	private String linkStatus;

	/**
	 * 备注
	 */
	@ApiField("memo")
	private String memo;

	/**
	 * 业务操作参与方客户名称
	 */
	@ApiField("op_cust_name")
	private String opCustName;

	/**
	 * 补充说明
	 */
	@ApiField("origin_biz_memo")
	private String originBizMemo;

	/**
	 * 对方银行户名
	 */
	@ApiField("other_account_name")
	private String otherAccountName;

	/**
	 * 对方银行账号
	 */
	@ApiField("other_account_no")
	private String otherAccountNo;

	/**
	 * 对方账号类型
	 */
	@ApiField("other_account_type")
	private String otherAccountType;

	/**
	 * 对方开户行
	 */
	@ApiField("other_inst_name")
	private String otherInstName;

	/**
	 * 关联凭证
	 */
	@ApiField("rel_voucher_id")
	private String relVoucherId;

	/**
	 * 流水状态
	 */
	@ApiField("status")
	private String status;

	/**
	 * 子账户号，目前仅招行流水可能返回
	 */
	@ApiField("sub_account_no")
	private String subAccountNo;

	/**
	 * 流水去向
	 */
	@ApiField("target")
	private String target;

	/**
	 * 流水去向账号
	 */
	@ApiField("target_account_no")
	private String targetAccountNo;

	/**
	 * 流水算法打标推荐值1
	 */
	@ApiField("top_1_predict_type")
	private String top1PredictType;

	/**
	 * 流水算法打标推荐值2
	 */
	@ApiField("top_2_predict_type")
	private String top2PredictType;

	/**
	 * 流水算法打标推荐值3
	 */
	@ApiField("top_3_predict_type")
	private String top3PredictType;

	/**
	 * 交易金额，单位美元，小数点2位
	 */
	@ApiField("trans_amount")
	private String transAmount;

	/**
	 * 交易方向
	 */
	@ApiField("trans_direction")
	private String transDirection;

	/**
	 * 银行交易日期，格式为yyyy-MM-dd HH:mm:ss
	 */
	@ApiField("trans_dt")
	private String transDt;

	/**
	 * 流水类型
	 */
	@ApiField("voucher_type")
	private String voucherType;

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

	public String getAccountType() {
		return this.accountType;
	}
	public void setAccountType(String accountType) {
		this.accountType = accountType;
	}

	public String getBalance() {
		return this.balance;
	}
	public void setBalance(String balance) {
		this.balance = balance;
	}

	public String getBizType() {
		return this.bizType;
	}
	public void setBizType(String bizType) {
		this.bizType = bizType;
	}

	public String getCcy() {
		return this.ccy;
	}
	public void setCcy(String ccy) {
		this.ccy = ccy;
	}

	public String getCentFactor() {
		return this.centFactor;
	}
	public void setCentFactor(String centFactor) {
		this.centFactor = centFactor;
	}

	public String getCreditAmount() {
		return this.creditAmount;
	}
	public void setCreditAmount(String creditAmount) {
		this.creditAmount = creditAmount;
	}

	public String getCustName() {
		return this.custName;
	}
	public void setCustName(String custName) {
		this.custName = custName;
	}

	public String getDebitAmount() {
		return this.debitAmount;
	}
	public void setDebitAmount(String debitAmount) {
		this.debitAmount = debitAmount;
	}

	public String getDistinguishMemo() {
		return this.distinguishMemo;
	}
	public void setDistinguishMemo(String distinguishMemo) {
		this.distinguishMemo = distinguishMemo;
	}

	public String getDistinguishResult() {
		return this.distinguishResult;
	}
	public void setDistinguishResult(String distinguishResult) {
		this.distinguishResult = distinguishResult;
	}

	public String getDistinguishResultMsg() {
		return this.distinguishResultMsg;
	}
	public void setDistinguishResultMsg(String distinguishResultMsg) {
		this.distinguishResultMsg = distinguishResultMsg;
	}

	public String getDistinguishType() {
		return this.distinguishType;
	}
	public void setDistinguishType(String distinguishType) {
		this.distinguishType = distinguishType;
	}

	public String getEreconCollectReceiptNo() {
		return this.ereconCollectReceiptNo;
	}
	public void setEreconCollectReceiptNo(String ereconCollectReceiptNo) {
		this.ereconCollectReceiptNo = ereconCollectReceiptNo;
	}

	public String getEreconInnerAccountNo() {
		return this.ereconInnerAccountNo;
	}
	public void setEreconInnerAccountNo(String ereconInnerAccountNo) {
		this.ereconInnerAccountNo = ereconInnerAccountNo;
	}

	public String getFinBizCode() {
		return this.finBizCode;
	}
	public void setFinBizCode(String finBizCode) {
		this.finBizCode = finBizCode;
	}

	public String getFinBizName() {
		return this.finBizName;
	}
	public void setFinBizName(String finBizName) {
		this.finBizName = finBizName;
	}

	public String getFundlogSource() {
		return this.fundlogSource;
	}
	public void setFundlogSource(String fundlogSource) {
		this.fundlogSource = fundlogSource;
	}

	public String getHisSta() {
		return this.hisSta;
	}
	public void setHisSta(String hisSta) {
		this.hisSta = hisSta;
	}

	public String getId() {
		return this.id;
	}
	public void setId(String id) {
		this.id = id;
	}

	public String getInstId() {
		return this.instId;
	}
	public void setInstId(String instId) {
		this.instId = instId;
	}

	public String getInstName() {
		return this.instName;
	}
	public void setInstName(String instName) {
		this.instName = instName;
	}

	public String getInstSerialNo() {
		return this.instSerialNo;
	}
	public void setInstSerialNo(String instSerialNo) {
		this.instSerialNo = instSerialNo;
	}

	public String getIsFevFcOu() {
		return this.isFevFcOu;
	}
	public void setIsFevFcOu(String isFevFcOu) {
		this.isFevFcOu = isFevFcOu;
	}

	public String getLinkNo() {
		return this.linkNo;
	}
	public void setLinkNo(String linkNo) {
		this.linkNo = linkNo;
	}

	public String getLinkStatus() {
		return this.linkStatus;
	}
	public void setLinkStatus(String linkStatus) {
		this.linkStatus = linkStatus;
	}

	public String getMemo() {
		return this.memo;
	}
	public void setMemo(String memo) {
		this.memo = memo;
	}

	public String getOpCustName() {
		return this.opCustName;
	}
	public void setOpCustName(String opCustName) {
		this.opCustName = opCustName;
	}

	public String getOriginBizMemo() {
		return this.originBizMemo;
	}
	public void setOriginBizMemo(String originBizMemo) {
		this.originBizMemo = originBizMemo;
	}

	public String getOtherAccountName() {
		return this.otherAccountName;
	}
	public void setOtherAccountName(String otherAccountName) {
		this.otherAccountName = otherAccountName;
	}

	public String getOtherAccountNo() {
		return this.otherAccountNo;
	}
	public void setOtherAccountNo(String otherAccountNo) {
		this.otherAccountNo = otherAccountNo;
	}

	public String getOtherAccountType() {
		return this.otherAccountType;
	}
	public void setOtherAccountType(String otherAccountType) {
		this.otherAccountType = otherAccountType;
	}

	public String getOtherInstName() {
		return this.otherInstName;
	}
	public void setOtherInstName(String otherInstName) {
		this.otherInstName = otherInstName;
	}

	public String getRelVoucherId() {
		return this.relVoucherId;
	}
	public void setRelVoucherId(String relVoucherId) {
		this.relVoucherId = relVoucherId;
	}

	public String getStatus() {
		return this.status;
	}
	public void setStatus(String status) {
		this.status = status;
	}

	public String getSubAccountNo() {
		return this.subAccountNo;
	}
	public void setSubAccountNo(String subAccountNo) {
		this.subAccountNo = subAccountNo;
	}

	public String getTarget() {
		return this.target;
	}
	public void setTarget(String target) {
		this.target = target;
	}

	public String getTargetAccountNo() {
		return this.targetAccountNo;
	}
	public void setTargetAccountNo(String targetAccountNo) {
		this.targetAccountNo = targetAccountNo;
	}

	public String getTop1PredictType() {
		return this.top1PredictType;
	}
	public void setTop1PredictType(String top1PredictType) {
		this.top1PredictType = top1PredictType;
	}

	public String getTop2PredictType() {
		return this.top2PredictType;
	}
	public void setTop2PredictType(String top2PredictType) {
		this.top2PredictType = top2PredictType;
	}

	public String getTop3PredictType() {
		return this.top3PredictType;
	}
	public void setTop3PredictType(String top3PredictType) {
		this.top3PredictType = top3PredictType;
	}

	public String getTransAmount() {
		return this.transAmount;
	}
	public void setTransAmount(String transAmount) {
		this.transAmount = transAmount;
	}

	public String getTransDirection() {
		return this.transDirection;
	}
	public void setTransDirection(String transDirection) {
		this.transDirection = transDirection;
	}

	public String getTransDt() {
		return this.transDt;
	}
	public void setTransDt(String transDt) {
		this.transDt = transDt;
	}

	public String getVoucherType() {
		return this.voucherType;
	}
	public void setVoucherType(String voucherType) {
		this.voucherType = voucherType;
	}

}

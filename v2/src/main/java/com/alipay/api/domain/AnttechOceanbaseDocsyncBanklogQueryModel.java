package com.alipay.api.domain;

import java.util.List;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;

/**
 * 资金流水查询
 *
 * @author auto create
 * @since 1.0, 2026-11-03 21:42:59
 */
public class AnttechOceanbaseDocsyncBanklogQueryModel extends AlipayObject {

	private static final long serialVersionUID = 7417162457578594746L;

	/**
	 * 当前页码，默认值为1
	 */
	@ApiField("current_page")
	private Long currentPage;

	/**
	 * 打标备注
	 */
	@ApiField("dist_memo")
	private String distMemo;

	/**
	 * null
	 */
	@ApiListField("dist_type_list")
	@ApiField("string")
	private List<String> distTypeList;

	/**
	 * null
	 */
	@ApiListField("drct_list")
	@ApiField("string")
	private List<String> drctList;

	/**
	 * 客资类目
	 */
	@ApiField("erecon_biz_type_code")
	private String ereconBizTypeCode;

	/**
	 * null
	 */
	@ApiListField("fin_biz_code_list")
	@ApiField("string")
	private List<String> finBizCodeList;

	/**
	 * 查询流水来源
	 */
	@ApiField("fundlog_source")
	private String fundlogSource;

	/**
	 * 内部户账号
	 */
	@ApiField("inner_account_no")
	private String innerAccountNo;

	/**
	 * null
	 */
	@ApiListField("inst_id_list")
	@ApiField("string")
	private List<String> instIdList;

	/**
	 * 银行流水号
	 */
	@ApiField("inst_serial_no")
	private String instSerialNo;

	/**
	 * null
	 */
	@ApiListField("log_status")
	@ApiField("string")
	private List<String> logStatus;

	/**
	 * 备注
	 */
	@ApiField("memo")
	private String memo;

	/**
	 * 对方开户名称
	 */
	@ApiField("other_account_name")
	private String otherAccountName;

	/**
	 * 对方开户账号
	 */
	@ApiField("other_account_no")
	private String otherAccountNo;

	/**
	 * null
	 */
	@ApiListField("own_account_no_list")
	@ApiField("string")
	private List<String> ownAccountNoList;

	/**
	 * 每页条数，默认值为20
	 */
	@ApiField("page_size")
	private Long pageSize;

	/**
	 * 排序方式，可选值为ASC或DESC
	 */
	@ApiField("sort_type")
	private String sortType;

	/**
	 * 数据来源
	 */
	@ApiField("source")
	private String source;

	/**
	 * 银行交易结束日期，格式为yyyyMMdd
	 */
	@ApiField("trans_end_date")
	private String transEndDate;

	/**
	 * 银行交易起始日期，格式为yyyyMMdd
	 */
	@ApiField("trans_start_date")
	private String transStartDate;

	/**
	 * 流水ID
	 */
	@ApiField("voucher_id")
	private String voucherId;

	public Long getCurrentPage() {
		return this.currentPage;
	}
	public void setCurrentPage(Long currentPage) {
		this.currentPage = currentPage;
	}

	public String getDistMemo() {
		return this.distMemo;
	}
	public void setDistMemo(String distMemo) {
		this.distMemo = distMemo;
	}

	public List<String> getDistTypeList() {
		return this.distTypeList;
	}
	public void setDistTypeList(List<String> distTypeList) {
		this.distTypeList = distTypeList;
	}

	public List<String> getDrctList() {
		return this.drctList;
	}
	public void setDrctList(List<String> drctList) {
		this.drctList = drctList;
	}

	public String getEreconBizTypeCode() {
		return this.ereconBizTypeCode;
	}
	public void setEreconBizTypeCode(String ereconBizTypeCode) {
		this.ereconBizTypeCode = ereconBizTypeCode;
	}

	public List<String> getFinBizCodeList() {
		return this.finBizCodeList;
	}
	public void setFinBizCodeList(List<String> finBizCodeList) {
		this.finBizCodeList = finBizCodeList;
	}

	public String getFundlogSource() {
		return this.fundlogSource;
	}
	public void setFundlogSource(String fundlogSource) {
		this.fundlogSource = fundlogSource;
	}

	public String getInnerAccountNo() {
		return this.innerAccountNo;
	}
	public void setInnerAccountNo(String innerAccountNo) {
		this.innerAccountNo = innerAccountNo;
	}

	public List<String> getInstIdList() {
		return this.instIdList;
	}
	public void setInstIdList(List<String> instIdList) {
		this.instIdList = instIdList;
	}

	public String getInstSerialNo() {
		return this.instSerialNo;
	}
	public void setInstSerialNo(String instSerialNo) {
		this.instSerialNo = instSerialNo;
	}

	public List<String> getLogStatus() {
		return this.logStatus;
	}
	public void setLogStatus(List<String> logStatus) {
		this.logStatus = logStatus;
	}

	public String getMemo() {
		return this.memo;
	}
	public void setMemo(String memo) {
		this.memo = memo;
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

	public List<String> getOwnAccountNoList() {
		return this.ownAccountNoList;
	}
	public void setOwnAccountNoList(List<String> ownAccountNoList) {
		this.ownAccountNoList = ownAccountNoList;
	}

	public Long getPageSize() {
		return this.pageSize;
	}
	public void setPageSize(Long pageSize) {
		this.pageSize = pageSize;
	}

	public String getSortType() {
		return this.sortType;
	}
	public void setSortType(String sortType) {
		this.sortType = sortType;
	}

	public String getSource() {
		return this.source;
	}
	public void setSource(String source) {
		this.source = source;
	}

	public String getTransEndDate() {
		return this.transEndDate;
	}
	public void setTransEndDate(String transEndDate) {
		this.transEndDate = transEndDate;
	}

	public String getTransStartDate() {
		return this.transStartDate;
	}
	public void setTransStartDate(String transStartDate) {
		this.transStartDate = transStartDate;
	}

	public String getVoucherId() {
		return this.voucherId;
	}
	public void setVoucherId(String voucherId) {
		this.voucherId = voucherId;
	}

}

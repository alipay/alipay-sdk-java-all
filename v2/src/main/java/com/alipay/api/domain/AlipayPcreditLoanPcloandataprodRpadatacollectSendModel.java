package com.alipay.api.domain;

import java.util.List;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;

/**
 * 借呗数据产品对接数科rpa数据申请通知
 *
 * @author auto create
 * @since 1.0, 2026-12-04 11:48:00
 */
public class AlipayPcreditLoanPcloandataprodRpadatacollectSendModel extends AlipayObject {

	private static final long serialVersionUID = 3453178226827125297L;

	/**
	 * null
	 */
	@ApiListField("file_list")
	@ApiField("string")
	private List<String> fileList;

	/**
	 * null
	 */
	@ApiListField("indicator_file_list")
	@ApiField("string")
	private List<String> indicatorFileList;

	/**
	 * 智能辅助决策报告URL
	 */
	@ApiField("indicator_report_url")
	private String indicatorReportUrl;

	/**
	 * 发票指标文件解密对称钥信封
	 */
	@ApiField("indicator_secret")
	private String indicatorSecret;

	/**
	 * 租户号
	 */
	@ApiField("inst_code")
	private String instCode;

	/**
	 * 纳税人识别号
	 */
	@ApiField("nsrsbh")
	private String nsrsbh;

	/**
	 * 标识一次数据请求的id，由智信产生，通知时透传
	 */
	@ApiField("request_id")
	private String requestId;

	/**
	 * 发票文件解密对称钥信封
	 */
	@ApiField("secret")
	private String secret;

	/**
	 * null
	 */
	@ApiListField("tax_file_list")
	@ApiField("string")
	private List<String> taxFileList;

	/**
	 * null
	 */
	@ApiListField("tax_indicator_file_list")
	@ApiField("string")
	private List<String> taxIndicatorFileList;

	/**
	 * 税务指标文件解密对称钥信封
	 */
	@ApiField("tax_indicator_secret")
	private String taxIndicatorSecret;

	/**
	 * 税务文件解密对称钥信封
	 */
	@ApiField("tax_secret")
	private String taxSecret;

	/**
	 * 税务文件总个数
	 */
	@ApiField("tax_total_num")
	private Long taxTotalNum;

	/**
	 * 异步推送系统时间
	 */
	@ApiField("timestamp_biz")
	private String timestampBiz;

	/**
	 * 发票总数
	 */
	@ApiField("total_num")
	private Long totalNum;

	public List<String> getFileList() {
		return this.fileList;
	}
	public void setFileList(List<String> fileList) {
		this.fileList = fileList;
	}

	public List<String> getIndicatorFileList() {
		return this.indicatorFileList;
	}
	public void setIndicatorFileList(List<String> indicatorFileList) {
		this.indicatorFileList = indicatorFileList;
	}

	public String getIndicatorReportUrl() {
		return this.indicatorReportUrl;
	}
	public void setIndicatorReportUrl(String indicatorReportUrl) {
		this.indicatorReportUrl = indicatorReportUrl;
	}

	public String getIndicatorSecret() {
		return this.indicatorSecret;
	}
	public void setIndicatorSecret(String indicatorSecret) {
		this.indicatorSecret = indicatorSecret;
	}

	public String getInstCode() {
		return this.instCode;
	}
	public void setInstCode(String instCode) {
		this.instCode = instCode;
	}

	public String getNsrsbh() {
		return this.nsrsbh;
	}
	public void setNsrsbh(String nsrsbh) {
		this.nsrsbh = nsrsbh;
	}

	public String getRequestId() {
		return this.requestId;
	}
	public void setRequestId(String requestId) {
		this.requestId = requestId;
	}

	public String getSecret() {
		return this.secret;
	}
	public void setSecret(String secret) {
		this.secret = secret;
	}

	public List<String> getTaxFileList() {
		return this.taxFileList;
	}
	public void setTaxFileList(List<String> taxFileList) {
		this.taxFileList = taxFileList;
	}

	public List<String> getTaxIndicatorFileList() {
		return this.taxIndicatorFileList;
	}
	public void setTaxIndicatorFileList(List<String> taxIndicatorFileList) {
		this.taxIndicatorFileList = taxIndicatorFileList;
	}

	public String getTaxIndicatorSecret() {
		return this.taxIndicatorSecret;
	}
	public void setTaxIndicatorSecret(String taxIndicatorSecret) {
		this.taxIndicatorSecret = taxIndicatorSecret;
	}

	public String getTaxSecret() {
		return this.taxSecret;
	}
	public void setTaxSecret(String taxSecret) {
		this.taxSecret = taxSecret;
	}

	public Long getTaxTotalNum() {
		return this.taxTotalNum;
	}
	public void setTaxTotalNum(Long taxTotalNum) {
		this.taxTotalNum = taxTotalNum;
	}

	public String getTimestampBiz() {
		return this.timestampBiz;
	}
	public void setTimestampBiz(String timestampBiz) {
		this.timestampBiz = timestampBiz;
	}

	public Long getTotalNum() {
		return this.totalNum;
	}
	public void setTotalNum(Long totalNum) {
		this.totalNum = totalNum;
	}

}

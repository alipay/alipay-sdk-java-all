package com.alipay.api.domain;

import java.util.List;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;

/**
 * 信用支付先采后付确认收货接口
 *
 * @author auto create
 * @since 1.0, 2026-11-26 19:33:16
 */
public class AlipayTradeCreditGoodsConfirmModel extends AlipayObject {

	private static final long serialVersionUID = 6242897947439251645L;

	/**
	 * 参考先采后付垫资版专属文档
	 */
	@ApiField("credit_assessment")
	private String creditAssessment;

	/**
	 * 信用服务订单号
	 */
	@ApiField("credit_biz_order_id")
	private String creditBizOrderId;

	/**
	 * 先采后付垫资版文件信息
	 */
	@ApiListField("file_data")
	@ApiField("credit_file_data")
	private List<CreditFileData> fileData;

	public String getCreditAssessment() {
		return this.creditAssessment;
	}
	public void setCreditAssessment(String creditAssessment) {
		this.creditAssessment = creditAssessment;
	}

	public String getCreditBizOrderId() {
		return this.creditBizOrderId;
	}
	public void setCreditBizOrderId(String creditBizOrderId) {
		this.creditBizOrderId = creditBizOrderId;
	}

	public List<CreditFileData> getFileData() {
		return this.fileData;
	}
	public void setFileData(List<CreditFileData> fileData) {
		this.fileData = fileData;
	}

}

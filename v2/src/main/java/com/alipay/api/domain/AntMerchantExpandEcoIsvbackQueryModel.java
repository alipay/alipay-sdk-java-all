package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 生态供应商订单动销查询接口
 *
 * @author auto create
 * @since 1.0, 2026-11-30 14:58:23
 */
public class AntMerchantExpandEcoIsvbackQueryModel extends AlipayObject {

	private static final long serialVersionUID = 5317645675213566956L;

	/**
	 * 生态供应商公司编号
	 */
	@ApiField("eco_code")
	private String ecoCode;

	/**
	 * 指定数据版本日期（yyyyMMdd），传合法日期时仅查询 update_date = from_update_date。不传、null、空字符串或纯空格均不加日期条件，查询当前调用方可见全量；不默认昨日。参数名为兼容保留，不表示起始日期；非空非法日期返回参数错误
	 */
	@ApiField("from_update_date")
	private String fromUpdateDate;

	/**
	 * 交易平台订单号
	 */
	@ApiField("out_order_id")
	private String outOrderId;

	/**
	 * 页码从 1 递增，翻页至无下一页为止
	 */
	@ApiField("page_num")
	private Long pageNum;

	public String getEcoCode() {
		return this.ecoCode;
	}
	public void setEcoCode(String ecoCode) {
		this.ecoCode = ecoCode;
	}

	public String getFromUpdateDate() {
		return this.fromUpdateDate;
	}
	public void setFromUpdateDate(String fromUpdateDate) {
		this.fromUpdateDate = fromUpdateDate;
	}

	public String getOutOrderId() {
		return this.outOrderId;
	}
	public void setOutOrderId(String outOrderId) {
		this.outOrderId = outOrderId;
	}

	public Long getPageNum() {
		return this.pageNum;
	}
	public void setPageNum(Long pageNum) {
		this.pageNum = pageNum;
	}

}

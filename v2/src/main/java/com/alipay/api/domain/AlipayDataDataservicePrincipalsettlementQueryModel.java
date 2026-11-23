package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 灯火委托人结算数据查询
 *
 * @author auto create
 * @since 1.0, 2026-10-30 10:55:44
 */
public class AlipayDataDataservicePrincipalsettlementQueryModel extends AlipayObject {

	private static final long serialVersionUID = 7361376311637223822L;

	/**
	 * 商家标志,唯一值,在广告投放平台商家详情获取。
	 */
	@ApiField("principal_tag")
	private String principalTag;

	/**
	 * 结算日期，格式：YYYY-MM-DD； "type=DAY"时：如填写，则指定查询某一天的；如不填写，则拉取结算月份每一天
	 */
	@ApiField("settlement_date")
	private String settlementDate;

	/**
	 * 结算月份，格式：YYYY-MM
	 */
	@ApiField("settlement_month")
	private String settlementMonth;

	/**
	 * 查询类型：DAY-天粒度，MONTH-月粒度。
	 */
	@ApiField("type")
	private String type;

	public String getPrincipalTag() {
		return this.principalTag;
	}
	public void setPrincipalTag(String principalTag) {
		this.principalTag = principalTag;
	}

	public String getSettlementDate() {
		return this.settlementDate;
	}
	public void setSettlementDate(String settlementDate) {
		this.settlementDate = settlementDate;
	}

	public String getSettlementMonth() {
		return this.settlementMonth;
	}
	public void setSettlementMonth(String settlementMonth) {
		this.settlementMonth = settlementMonth;
	}

	public String getType() {
		return this.type;
	}
	public void setType(String type) {
		this.type = type;
	}

}

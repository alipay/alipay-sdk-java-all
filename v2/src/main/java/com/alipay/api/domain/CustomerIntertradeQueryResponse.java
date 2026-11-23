package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 按官网账号及站点返回的单个客户对象，不是列表。无有效客户或业务失败时为空或不返回。只读取已落库的信息，不触发咨询、更新或通知。
 *
 * @author auto create
 * @since 1.0, 2026-11-02 10:43:00
 */
public class CustomerIntertradeQueryResponse extends AlipayObject {

	private static final long serialVersionUID = 4266266854516771769L;

	/**
	 * 客户BID；未维护时可能不返回。
	 */
	@ApiField("bid")
	private String bid;

	/**
	 * 官网账号唯一绑定的客户CID。
	 */
	@ApiField("cid")
	private String cid;

	/**
	 * 客户名称；未维护时可能不返回。
	 */
	@ApiField("customer_name")
	private String customerName;

	/**
	 * 蚂蚁身份咨询后保存的经营主体：MYSK为网商（咨询返回B），MYGJ为国际（咨询返回P）；未识别时为空。
	 */
	@ApiField("fin_biz_entity")
	private String finBizEntity;

	/**
	 * 是否内部结算：0为否，1为是；历史未设置值默认返回0。
	 */
	@ApiField("internal_settlement_flag")
	private Long internalSettlementFlag;

	/**
	 * 已保存的关联方代码；未维护时为空。
	 */
	@ApiField("intertrade_ou_code")
	private String intertradeOuCode;

	/**
	 * 已保存的关联关系；未维护时为空。
	 */
	@ApiField("intertrade_relation")
	private String intertradeRelation;

	/**
	 * 以OB身份咨询后保存的关联交易类型；未维护时为空。
	 */
	@ApiField("intertrade_type")
	private String intertradeType;

	/**
	 * 去除DO/OS前缀后的官网账号。
	 */
	@ApiField("passport_id")
	private String passportId;

	/**
	 * DOMESTIC为国内，OVERSEAS为海外。
	 */
	@ApiField("region")
	private String region;

	public String getBid() {
		return this.bid;
	}
	public void setBid(String bid) {
		this.bid = bid;
	}

	public String getCid() {
		return this.cid;
	}
	public void setCid(String cid) {
		this.cid = cid;
	}

	public String getCustomerName() {
		return this.customerName;
	}
	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public String getFinBizEntity() {
		return this.finBizEntity;
	}
	public void setFinBizEntity(String finBizEntity) {
		this.finBizEntity = finBizEntity;
	}

	public Long getInternalSettlementFlag() {
		return this.internalSettlementFlag;
	}
	public void setInternalSettlementFlag(Long internalSettlementFlag) {
		this.internalSettlementFlag = internalSettlementFlag;
	}

	public String getIntertradeOuCode() {
		return this.intertradeOuCode;
	}
	public void setIntertradeOuCode(String intertradeOuCode) {
		this.intertradeOuCode = intertradeOuCode;
	}

	public String getIntertradeRelation() {
		return this.intertradeRelation;
	}
	public void setIntertradeRelation(String intertradeRelation) {
		this.intertradeRelation = intertradeRelation;
	}

	public String getIntertradeType() {
		return this.intertradeType;
	}
	public void setIntertradeType(String intertradeType) {
		this.intertradeType = intertradeType;
	}

	public String getPassportId() {
		return this.passportId;
	}
	public void setPassportId(String passportId) {
		this.passportId = passportId;
	}

	public String getRegion() {
		return this.region;
	}
	public void setRegion(String region) {
		this.region = region;
	}

}

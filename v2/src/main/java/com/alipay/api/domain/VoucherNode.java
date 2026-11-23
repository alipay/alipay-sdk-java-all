package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * null
 *
 * @author auto create
 * @since 1.0, 2026-11-11 18:38:00
 */
public class VoucherNode extends AlipayObject {

	private static final long serialVersionUID = 6575322521428417258L;

	/**
	 * 额度
	 */
	@ApiField("amount")
	private String amount;

	/**
	 * 终级大奖的奖品id
	 */
	@ApiField("award_id")
	private String awardId;

	/**
	 * 奖品规则
	 */
	@ApiField("award_rule")
	private String awardRule;

	/**
	 * 奖品类型
	 */
	@ApiField("award_type")
	private String awardType;

	/**
	 * 活动id
	 */
	@ApiField("camp_id")
	private String campId;

	/**
	 * 打卡次数
	 */
	@ApiField("check_number")
	private Long checkNumber;

	/**
	 * 总计需要打卡次数
	 */
	@ApiField("cost_quantity")
	private Long costQuantity;

	/**
	 * 自定义跳转链接
	 */
	@ApiField("customize_action_url")
	private String customizeActionUrl;

	/**
	 * 券描述
	 */
	@ApiField("description")
	private String description;

	/**
	 * 是否已领取
	 */
	@ApiField("has_apply")
	private Boolean hasApply;

	/**
	 * 是否有预算 有:true 无:false
	 */
	@ApiField("has_budget")
	private Boolean hasBudget;

	/**
	 * 是否已打卡
	 */
	@ApiField("has_check_in")
	private Boolean hasCheckIn;

	/**
	 * 跳转url
	 */
	@ApiField("jump_url")
	private String jumpUrl;

	/**
	 * 奖品id
	 */
	@ApiField("prize_id")
	private String prizeId;

	/**
	 * 奖品类型
	 */
	@ApiField("prize_type")
	private String prizeType;

	/**
	 * 抽奖地址
	 */
	@ApiField("raffle_url")
	private String raffleUrl;

	/**
	 * 推荐领奖一阶段流水id
	 */
	@ApiField("receive_order_id")
	private String receiveOrderId;

	/**
	 * 兑换码
	 */
	@ApiField("redeem_code")
	private String redeemCode;

	/**
	 * 关联业务id，如打卡点ID，进度id，需要保障唯一性，同一个业务id下的券只能有一个
	 */
	@ApiField("rel_biz_id")
	private String relBizId;

	/**
	 * 单位
	 */
	@ApiField("unit")
	private String unit;

	/**
	 * 用户是否可领取
	 */
	@ApiField("user_can_apply")
	private Boolean userCanApply;

	/**
	 * 券图片url
	 */
	@ApiField("voucher_image_url")
	private String voucherImageUrl;

	/**
	 * 券名称
	 */
	@ApiField("voucher_name")
	private String voucherName;

	/**
	 * 券id
	 */
	@ApiField("voucher_template_id")
	private String voucherTemplateId;

	/**
	 * 领券toast图片
	 */
	@ApiField("voucher_toast_image")
	private String voucherToastImage;

	/**
	 * 领券toast标题
	 */
	@ApiField("voucher_toast_title")
	private String voucherToastTitle;

	/**
	 * 领券toast文案
	 */
	@ApiField("voucher_toast_word")
	private String voucherToastWord;

	/**
	 * 券类型
	 */
	@ApiField("voucher_type")
	private String voucherType;

	public String getAmount() {
		return this.amount;
	}
	public void setAmount(String amount) {
		this.amount = amount;
	}

	public String getAwardId() {
		return this.awardId;
	}
	public void setAwardId(String awardId) {
		this.awardId = awardId;
	}

	public String getAwardRule() {
		return this.awardRule;
	}
	public void setAwardRule(String awardRule) {
		this.awardRule = awardRule;
	}

	public String getAwardType() {
		return this.awardType;
	}
	public void setAwardType(String awardType) {
		this.awardType = awardType;
	}

	public String getCampId() {
		return this.campId;
	}
	public void setCampId(String campId) {
		this.campId = campId;
	}

	public Long getCheckNumber() {
		return this.checkNumber;
	}
	public void setCheckNumber(Long checkNumber) {
		this.checkNumber = checkNumber;
	}

	public Long getCostQuantity() {
		return this.costQuantity;
	}
	public void setCostQuantity(Long costQuantity) {
		this.costQuantity = costQuantity;
	}

	public String getCustomizeActionUrl() {
		return this.customizeActionUrl;
	}
	public void setCustomizeActionUrl(String customizeActionUrl) {
		this.customizeActionUrl = customizeActionUrl;
	}

	public String getDescription() {
		return this.description;
	}
	public void setDescription(String description) {
		this.description = description;
	}

	public Boolean getHasApply() {
		return this.hasApply;
	}
	public void setHasApply(Boolean hasApply) {
		this.hasApply = hasApply;
	}

	public Boolean getHasBudget() {
		return this.hasBudget;
	}
	public void setHasBudget(Boolean hasBudget) {
		this.hasBudget = hasBudget;
	}

	public Boolean getHasCheckIn() {
		return this.hasCheckIn;
	}
	public void setHasCheckIn(Boolean hasCheckIn) {
		this.hasCheckIn = hasCheckIn;
	}

	public String getJumpUrl() {
		return this.jumpUrl;
	}
	public void setJumpUrl(String jumpUrl) {
		this.jumpUrl = jumpUrl;
	}

	public String getPrizeId() {
		return this.prizeId;
	}
	public void setPrizeId(String prizeId) {
		this.prizeId = prizeId;
	}

	public String getPrizeType() {
		return this.prizeType;
	}
	public void setPrizeType(String prizeType) {
		this.prizeType = prizeType;
	}

	public String getRaffleUrl() {
		return this.raffleUrl;
	}
	public void setRaffleUrl(String raffleUrl) {
		this.raffleUrl = raffleUrl;
	}

	public String getReceiveOrderId() {
		return this.receiveOrderId;
	}
	public void setReceiveOrderId(String receiveOrderId) {
		this.receiveOrderId = receiveOrderId;
	}

	public String getRedeemCode() {
		return this.redeemCode;
	}
	public void setRedeemCode(String redeemCode) {
		this.redeemCode = redeemCode;
	}

	public String getRelBizId() {
		return this.relBizId;
	}
	public void setRelBizId(String relBizId) {
		this.relBizId = relBizId;
	}

	public String getUnit() {
		return this.unit;
	}
	public void setUnit(String unit) {
		this.unit = unit;
	}

	public Boolean getUserCanApply() {
		return this.userCanApply;
	}
	public void setUserCanApply(Boolean userCanApply) {
		this.userCanApply = userCanApply;
	}

	public String getVoucherImageUrl() {
		return this.voucherImageUrl;
	}
	public void setVoucherImageUrl(String voucherImageUrl) {
		this.voucherImageUrl = voucherImageUrl;
	}

	public String getVoucherName() {
		return this.voucherName;
	}
	public void setVoucherName(String voucherName) {
		this.voucherName = voucherName;
	}

	public String getVoucherTemplateId() {
		return this.voucherTemplateId;
	}
	public void setVoucherTemplateId(String voucherTemplateId) {
		this.voucherTemplateId = voucherTemplateId;
	}

	public String getVoucherToastImage() {
		return this.voucherToastImage;
	}
	public void setVoucherToastImage(String voucherToastImage) {
		this.voucherToastImage = voucherToastImage;
	}

	public String getVoucherToastTitle() {
		return this.voucherToastTitle;
	}
	public void setVoucherToastTitle(String voucherToastTitle) {
		this.voucherToastTitle = voucherToastTitle;
	}

	public String getVoucherToastWord() {
		return this.voucherToastWord;
	}
	public void setVoucherToastWord(String voucherToastWord) {
		this.voucherToastWord = voucherToastWord;
	}

	public String getVoucherType() {
		return this.voucherType;
	}
	public void setVoucherType(String voucherType) {
		this.voucherType = voucherType;
	}

}

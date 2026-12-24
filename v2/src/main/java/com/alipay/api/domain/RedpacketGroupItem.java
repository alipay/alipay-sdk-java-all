package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * null
 *
 * @author auto create
 * @since 1.0, 2026-12-21 12:48:06
 */
public class RedpacketGroupItem extends AlipayObject {

	private static final long serialVersionUID = 1176568477867321585L;

	/**
	 * 本规格申请的包数，取正整数。同一码组内，各规格的『每包张数 × 申请包数』之和不得超过 100000 张。码组只有一套规格且每包 100 张时，最多可申请 1000 包
	 */
	@ApiField("apply_pack_count")
	private Long applyPackCount;

	/**
	 * 按张充值时，每包张数受码组总量约束，各规格的「每包张数 × 申请包数」合计最多 100000 张。
	 */
	@ApiField("cards_per_pack")
	private Long cardsPerPack;

	/**
	 * 描述注明「个人红包最大 500，企业红包最大 10000。取值大于 1 时须等于每包张数」。
	 */
	@ApiField("charge_mode")
	private Long chargeMode;

	/**
	 * 此规格的自定义封面 HTTPS URL，可在建组时送审
	 */
	@ApiField("cover_image_url")
	private String coverImageUrl;

	/**
	 * 红包类型
	 */
	@ApiField("phb_type")
	private String phbType;

	/**
	 * 接入时，如果需要可咨询产品或者开发获取
	 */
	@ApiField("theme_code")
	private String themeCode;

	public Long getApplyPackCount() {
		return this.applyPackCount;
	}
	public void setApplyPackCount(Long applyPackCount) {
		this.applyPackCount = applyPackCount;
	}

	public Long getCardsPerPack() {
		return this.cardsPerPack;
	}
	public void setCardsPerPack(Long cardsPerPack) {
		this.cardsPerPack = cardsPerPack;
	}

	public Long getChargeMode() {
		return this.chargeMode;
	}
	public void setChargeMode(Long chargeMode) {
		this.chargeMode = chargeMode;
	}

	public String getCoverImageUrl() {
		return this.coverImageUrl;
	}
	public void setCoverImageUrl(String coverImageUrl) {
		this.coverImageUrl = coverImageUrl;
	}

	public String getPhbType() {
		return this.phbType;
	}
	public void setPhbType(String phbType) {
		this.phbType = phbType;
	}

	public String getThemeCode() {
		return this.themeCode;
	}
	public void setThemeCode(String themeCode) {
		this.themeCode = themeCode;
	}

}

package com.alipay.api.domain;

import java.util.List;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;

/**
 * 虚拟履约信息
 *
 * @author auto create
 * @since 1.0, 2026-11-16 20:42:23
 */
public class VirtualInfoDTO extends AlipayObject {

	private static final long serialVersionUID = 2535786527525778263L;

	/**
	 * 卡密信息
	 */
	@ApiListField("card_secret")
	@ApiField("card_secret_d_t_o")
	private List<CardSecretDTO> cardSecret;

	/**
	 * 链接
	 */
	@ApiField("virtual_use_jump_url")
	private String virtualUseJumpUrl;

	public List<CardSecretDTO> getCardSecret() {
		return this.cardSecret;
	}
	public void setCardSecret(List<CardSecretDTO> cardSecret) {
		this.cardSecret = cardSecret;
	}

	public String getVirtualUseJumpUrl() {
		return this.virtualUseJumpUrl;
	}
	public void setVirtualUseJumpUrl(String virtualUseJumpUrl) {
		this.virtualUseJumpUrl = virtualUseJumpUrl;
	}

}

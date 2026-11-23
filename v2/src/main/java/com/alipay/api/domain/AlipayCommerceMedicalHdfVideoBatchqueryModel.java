package com.alipay.api.domain;

import java.util.List;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;

/**
 * 好大夫视频链接批量查询接口
 *
 * @author auto create
 * @since 1.0, 2026-11-10 21:48:00
 */
public class AlipayCommerceMedicalHdfVideoBatchqueryModel extends AlipayObject {

	private static final long serialVersionUID = 4817147241436378842L;

	/**
	 * 鉴权
	 */
	@ApiField("auth")
	private String auth;

	/**
	 * 鉴权参数
	 */
	@ApiField("auth_params")
	private String authParams;

	/**
	 * 业务标识
	 */
	@ApiField("biz")
	private String biz;

	/**
	 * URL有效期（秒，默认3600）
	 */
	@ApiField("expire_seconds")
	private Long expireSeconds;

	/**
	 * 调用方用户ID
	 */
	@ApiField("owner_id")
	private Long ownerId;

	/**
	 * null
	 */
	@ApiListField("video_id_list")
	@ApiField("number")
	private List<Long> videoIdList;

	public String getAuth() {
		return this.auth;
	}
	public void setAuth(String auth) {
		this.auth = auth;
	}

	public String getAuthParams() {
		return this.authParams;
	}
	public void setAuthParams(String authParams) {
		this.authParams = authParams;
	}

	public String getBiz() {
		return this.biz;
	}
	public void setBiz(String biz) {
		this.biz = biz;
	}

	public Long getExpireSeconds() {
		return this.expireSeconds;
	}
	public void setExpireSeconds(Long expireSeconds) {
		this.expireSeconds = expireSeconds;
	}

	public Long getOwnerId() {
		return this.ownerId;
	}
	public void setOwnerId(Long ownerId) {
		this.ownerId = ownerId;
	}

	public List<Long> getVideoIdList() {
		return this.videoIdList;
	}
	public void setVideoIdList(List<Long> videoIdList) {
		this.videoIdList = videoIdList;
	}

}

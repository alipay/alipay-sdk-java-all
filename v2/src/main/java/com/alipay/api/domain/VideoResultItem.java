package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 用于批量返回学生运动打卡视频检测结果
 *
 * @author auto create
 * @since 1.0, 2026-12-21 11:39:12
 */
public class VideoResultItem extends AlipayObject {

	private static final long serialVersionUID = 8527819197834486547L;

	/**
	 * 运动个数，单位：个
	 */
	@ApiField("count")
	private String count;

	/**
	 * 是否重复上传
	 */
	@ApiField("duplicated")
	private String duplicated;

	/**
	 * 运动有效时长（单位：秒）
	 */
	@ApiField("motion_duration_s")
	private String motionDurationS;

	/**
	 * 运动视频无效错误原因
	 */
	@ApiField("sport_invalid_reason")
	private String sportInvalidReason;

	/**
	 * 运动视频有效性
	 */
	@ApiField("sport_valid")
	private String sportValid;

	/**
	 * 视频时长,单位：秒
	 */
	@ApiField("video_duration")
	private String videoDuration;

	/**
	 * 视频抽帧截图
	 */
	@ApiField("video_frame")
	private String videoFrame;

	/**
	 * 视频检测结果ID
	 */
	@ApiField("video_result_id")
	private String videoResultId;

	public String getCount() {
		return this.count;
	}
	public void setCount(String count) {
		this.count = count;
	}

	public String getDuplicated() {
		return this.duplicated;
	}
	public void setDuplicated(String duplicated) {
		this.duplicated = duplicated;
	}

	public String getMotionDurationS() {
		return this.motionDurationS;
	}
	public void setMotionDurationS(String motionDurationS) {
		this.motionDurationS = motionDurationS;
	}

	public String getSportInvalidReason() {
		return this.sportInvalidReason;
	}
	public void setSportInvalidReason(String sportInvalidReason) {
		this.sportInvalidReason = sportInvalidReason;
	}

	public String getSportValid() {
		return this.sportValid;
	}
	public void setSportValid(String sportValid) {
		this.sportValid = sportValid;
	}

	public String getVideoDuration() {
		return this.videoDuration;
	}
	public void setVideoDuration(String videoDuration) {
		this.videoDuration = videoDuration;
	}

	public String getVideoFrame() {
		return this.videoFrame;
	}
	public void setVideoFrame(String videoFrame) {
		this.videoFrame = videoFrame;
	}

	public String getVideoResultId() {
		return this.videoResultId;
	}
	public void setVideoResultId(String videoResultId) {
		this.videoResultId = videoResultId;
	}

}

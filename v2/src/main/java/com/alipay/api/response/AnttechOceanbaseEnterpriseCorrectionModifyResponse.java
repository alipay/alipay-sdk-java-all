package com.alipay.api.response;

import java.util.List;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;
import com.alipay.api.domain.EnterpriseCorrectionChangeDTO;
import com.alipay.api.domain.EnterpriseCorrectionEntityDTO;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: anttech.oceanbase.enterprise.correction.modify response.
 * 
 * @author auto create
 * @since 1.0, 2026-12-11 14:22:59
 */
public class AnttechOceanbaseEnterpriseCorrectionModifyResponse extends AlipayResponse {

	private static final long serialVersionUID = 1778971122549292746L;

	/** 
	 * 执行成功时返回实际更新的行数。未发生变更时为 0。
	 */
	@ApiField("affected_rows")
	private Long affectedRows;

	/** 
	 * 预检或执行成功后返回的字段变更列表，无差异时为空列表或省略。
	 */
	@ApiListField("changes")
	@ApiField("enterprise_correction_change_d_t_o")
	private List<EnterpriseCorrectionChangeDTO> changes;

	/** 
	 * 预检成功时返回变更前的当前企业资料和关联信息。
	 */
	@ApiField("entity")
	private EnterpriseCorrectionEntityDTO entity;

	/** 
	 * 预检成功时返回的 Unix 毫秒到期时间。
	 */
	@ApiField("expires_at")
	private Long expiresAt;

	/** 
	 * 执行成功时返回，用于关联该次操作的原有行备份。
	 */
	@ApiField("operation_id")
	private String operationId;

	/** 
	 * 预检成功时返回。调用执行操作时原样传回，有效期 10 分钟。
	 */
	@ApiField("snapshot_token")
	private String snapshotToken;

	/** 
	 * 执行成功时返回。COMMITTED 表示已提交，NO_CHANGE 表示目标值与当前值一致。
	 */
	@ApiField("status")
	private String status;

	/** 
	 * 主账号预检成功后返回的目标手机号或邮箱。
	 */
	@ApiField("target_account")
	private String targetAccount;

	/** 
	 * 主账号预检成功后返回的目标 OceanBase 通行证 ID。
	 */
	@ApiField("target_uid")
	private String targetUid;

	public void setAffectedRows(Long affectedRows) {
		this.affectedRows = affectedRows;
	}
	public Long getAffectedRows( ) {
		return this.affectedRows;
	}

	public void setChanges(List<EnterpriseCorrectionChangeDTO> changes) {
		this.changes = changes;
	}
	public List<EnterpriseCorrectionChangeDTO> getChanges( ) {
		return this.changes;
	}

	public void setEntity(EnterpriseCorrectionEntityDTO entity) {
		this.entity = entity;
	}
	public EnterpriseCorrectionEntityDTO getEntity( ) {
		return this.entity;
	}

	public void setExpiresAt(Long expiresAt) {
		this.expiresAt = expiresAt;
	}
	public Long getExpiresAt( ) {
		return this.expiresAt;
	}

	public void setOperationId(String operationId) {
		this.operationId = operationId;
	}
	public String getOperationId( ) {
		return this.operationId;
	}

	public void setSnapshotToken(String snapshotToken) {
		this.snapshotToken = snapshotToken;
	}
	public String getSnapshotToken( ) {
		return this.snapshotToken;
	}

	public void setStatus(String status) {
		this.status = status;
	}
	public String getStatus( ) {
		return this.status;
	}

	public void setTargetAccount(String targetAccount) {
		this.targetAccount = targetAccount;
	}
	public String getTargetAccount( ) {
		return this.targetAccount;
	}

	public void setTargetUid(String targetUid) {
		this.targetUid = targetUid;
	}
	public String getTargetUid( ) {
		return this.targetUid;
	}

}

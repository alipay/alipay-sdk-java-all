package com.alipay.api.response;

import java.util.List;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;
import com.alipay.api.domain.MessageRecordDTO;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.eco.cityservice.message.record.query response.
 * 
 * @author auto create
 * @since 1.0, 2026-11-13 14:23:03
 */
public class AlipayEcoCityserviceMessageRecordQueryResponse extends AlipayResponse {

	private static final long serialVersionUID = 8187795823741325158L;

	/** 
	 * null
	 */
	@ApiListField("data")
	@ApiField("message_record_d_t_o")
	private List<MessageRecordDTO> data;

	public void setData(List<MessageRecordDTO> data) {
		this.data = data;
	}
	public List<MessageRecordDTO> getData( ) {
		return this.data;
	}

}

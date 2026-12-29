package com.join_in.common_models;

import java.util.List;

public record EditPostGatewayRq(String postIdentity,
                                String authorIdentity,
                                String groupIdentity,
                                String content,
                                byte[] image,
                                String youtubeUrl,
                                String pollQuestion,
                                List<EditPollOptionsGatewayRq> pollOptions) {
}

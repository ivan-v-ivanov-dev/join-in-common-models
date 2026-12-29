package com.join_in.common_models;

import java.util.List;

public record EditPostRpGatewayService(String postIdentity,
                                       String authorIdentity,
                                       String groupIdentity,
                                       String content,
                                       boolean hasText,
                                       boolean hasImage,
                                       boolean hasVideo,
                                       boolean poll,
                                       String image,
                                       String youtubeUrl,
                                       String pollQuestion,
                                       List<EditPollOptionRpGatewayService> pollOptions) {
}

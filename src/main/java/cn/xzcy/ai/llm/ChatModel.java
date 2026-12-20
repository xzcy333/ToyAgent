package cn.xzcy.ai.llm;

import java.util.List;

public interface ChatModel {

    String chat(List<Message> messages);
}

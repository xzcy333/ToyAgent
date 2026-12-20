package cn.xzcy.ai.agent.step01;

import cn.xzcy.ai.agent.Agent;
import cn.xzcy.ai.llm.ChatModel;
import cn.xzcy.ai.llm.Message;
import cn.xzcy.ai.llm.OpenAiChatModel;

import java.util.List;

public interface ChatAgent extends Agent {

    class Impl implements ChatAgent {

        private final ChatModel model;

        public Impl(ChatModel model) {
            this.model = model;
        }

        @Override
        public String name() {
            return "step01 - 对话智能体";
        }

        @Override
        public String chat(String input) {
            return model.chat(List.of(Message.user(input)));
        }
    }

    public static void main(String[] args) {
        ChatModel chatModel = new OpenAiChatModel("","","");
        Impl impl = new Impl(chatModel);
        String chat = impl.chat("用一句话介绍你自己");
        System.out.println(chat);
    }
}

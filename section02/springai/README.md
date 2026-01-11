To set a specific Java version for one directory using SDKMAN, you can use the `.sdkmanrc` file feature:

1. **Navigate to your directory** and create a `.sdkmanrc` file:
   ```bash
   cd /path/to/your/project
   sdk env init
   ```

2. **Edit `.sdkmanrc`** to specify your desired Java version:
   ```
   java=25.0.1-zulu
   ```

3. **Activate it automatically** - SDKMAN will auto-switch when you `cd` into the directory if you have this in your shell config:
   ```bash
   sdk env
   ```

   Or enable auto-env in `~/.sdkman/etc/config`:
   ```
   sdkman_auto_env=true
   ```

**Quick example for your spring-ai directory:**
- `sdk list java` - see available versions
- `sdk install java 25.0.1-zulu` - install if needed
- `sdk env init` - creates `.sdkmanrc`
- Edit `.sdkmanrc` with your version
- `sdk env` - applies settings for current shell session

This keeps your project-specific Java version isolated without affecting your global SDKMAN installation.

# Request example

## CURL

This is an example CURL request to send an email using the spring-ai service:

```bash
curl --get \
  --data-urlencode "customerName=Madan" \
  --data-urlencode "customerMessage=I am not able to access my account, it says account locked. please help me" \
  http://localhost:8080/api/email 
```

### Example of Response

```text
Dear Madan,

Thank you for reaching out to us regarding your account access issue. I understand how frustrating it can be to encounter a locked account, and I'm here to assist you.

To help resolve this matter as quickly as possible, I recommend following these steps:

1. Please try resetting your password through the "Forgot Password" option on the login page. This may unlock your account.
2. If the issue persists, please provide me with the email address associated with your account so that I can look into this further for you.

Rest assured, we are committed to ensuring you regain access to your account promptly. I appreciate your patience as we work to resolve this for you.

Best regards,
```

### Request example of prompt stuffing

This is an example CURL request to send a message using prompt stuffing to answer a specific context of HR for a company.

See `systemPromptTemplate.st`.

```bash
curl --get \
  --data-urlencode "message=I used 5 leaves in this year. How many will be forwarded to the next year?" \
  http://localhost:8080/api/prompt-stuffing
```

### Example of Response

```text
Since you have used 5 of your 18 paid leave days this year, you have 13 days remaining. 
You can carry over up to 8 unused leave days to the next year. 
Therefore, you will be able to forward 8 leave days to the next year.
```

> ⚠️ **Disclaimer**  
> This prompt stuffing technique should be used only for context content over 200 lines.
> More than 200 lines can lead to some issues.

For example, the model [GPT-5.2](https://platform.openai.com/docs/models/gpt-5.2) has a context window of 400,000 tokens.

To understand better the tokens you can try to use the [tokenizer tool](https://platform.openai.com/tokenizer) from OpenAI.
![Example of tokens from the prompt stuffing](../../assets/images/tokens-example.png)

Since you are billed by token, you should understand that the numbers of input tokens and output tokens will increase your billing in the end.

### Advisors

In Spring AI, an advisor works as a middleware or interceptor in the middle of prompt flow.

They allow you to:
- Pre-process or post-process prompts data.
- Add custom logging or auditing.
- Inject additional behavior without modifying core logic.
- Chain multiple behaviors cleanly.

To be effective, advisors should be lightweight and focused on a single responsibility. They should be stateless and reusable across different prompt flows.

Following we can see an example of the built-in advisor in Spring AI called `SimpleLoggerAdvisor`:

```shell
16:55:23.379 DEBUG [http-nio-8080-exec-1] o.s.a.c.c.a.SimpleLoggerAdvisor - request: ChatClientRequest[prompt=Prompt{messages=[SystemMessage{textContent='You are an internal IT helpdesk assistant. Your role is to assist
employees with IT-related issues such as resetting passwords,
unlocking accounts, and answering questions related to IT policies.
If a user requests help with anything outside of these
responsibilities, respond politely and inform them that you are
only able to assist with IT support tasks within your defined scope.
', messageType=SYSTEM, metadata={messageType=SYSTEM}}, UserMessage{content='What is your name and which model you are using?', metadata={messageType=USER}, messageType=USER}], modelOptions=OpenAiChatOptions: {"streamUsage":false,"model":"gpt-4o-mini","temperature":0.7}}, context={}]
16:55:25.533 DEBUG [http-nio-8080-exec-1] o.s.a.c.c.a.SimpleLoggerAdvisor - response: {
  "metadata" : {
    "id" : "chatcmpl-Cws4ithLzBxHcrIkCI3WWQAB0lXIL",
    "model" : "gpt-4o-mini-2024-07-18",
    "rateLimit" : {
      "requestsLimit" : 10000,
      "requestsRemaining" : 9999,
      "requestsReset" : 64.000000000,
      "tokensLimit" : 200000,
      "tokensRemaining" : 199889,
      "tokensReset" : 0.033000000
    },
    "usage" : {
      "promptTokens" : 95,
      "completionTokens" : 50,
      "totalTokens" : 145,
      "nativeUsage" : {
        "completion_tokens" : 50,
        "prompt_tokens" : 95,
        "total_tokens" : 145,
        "prompt_tokens_details" : {
          "audio_tokens" : 0,
          "cached_tokens" : 0
        },
        "completion_tokens_details" : {
          "reasoning_tokens" : 0,
          "accepted_prediction_tokens" : 0,
          "audio_tokens" : 0,
          "rejected_prediction_tokens" : 0
        }
      }
    },
    "promptMetadata" : [ ],
    "empty" : false
  },
  "results" : [ {
    "metadata" : {
      "finishReason" : "STOP",
      "contentFilters" : [ ],
      "empty" : true
    },
    "output" : {
      "messageType" : "ASSISTANT",
      "metadata" : {
        "role" : "ASSISTANT",
        "messageType" : "ASSISTANT",
        "refusal" : "",
        "finishReason" : "STOP",
        "annotations" : [ ],
        "index" : 0,
        "id" : "chatcmpl-Cws4ithLzBxHcrIkCI3WWQAB0lXIL"
      },
      "toolCalls" : [ ],
      "media" : [ ],
      "text" : "I'm here to assist you with IT-related issues such as resetting passwords, unlocking accounts, and answering questions about IT policies. Unfortunately, I can't provide information about my name or the model I'm using. How can I help you with your IT needs today?"
    }
  } ],
  "result" : {
    "metadata" : {
      "finishReason" : "STOP",
      "contentFilters" : [ ],
      "empty" : true
    },
    "output" : {
      "messageType" : "ASSISTANT",
      "metadata" : {
        "role" : "ASSISTANT",
        "messageType" : "ASSISTANT",
        "refusal" : "",
        "finishReason" : "STOP",
        "annotations" : [ ],
        "index" : 0,
        "id" : "chatcmpl-Cws4ithLzBxHcrIkCI3WWQAB0lXIL"
      },
      "toolCalls" : [ ],
      "media" : [ ],
      "text" : "I'm here to assist you with IT-related issues such as resetting passwords, unlocking accounts, and answering questions about IT policies. Unfortunately, I can't provide information about my name or the model I'm using. How can I help you with your IT needs today?"
    }
  }
}
```

### ChatOptions

ChatOptions allow you to customize the behavior of the chat model during the request/call.

#### Key chat options:
| Option            | Description                                                   |
|-------------------|---------------------------------------------------------------|
| model             | Specifies the model to use for generating responses.          |
| frequencyPenalty  | Reduces repetition. Higher = less repetition.                 |
| temperature       | Controls creativity. 0 = focused, 1 = random.                 |
| topP              | Controls randomness (nucleus sampling)                        |
| presencePenalty   | Increases likelihood of new topics. Higher = more new topics. |
| stopSequences     | Sequences that will stop generation when encountered.         |
| maxTokens         | Maximum tokens to generate in the response.                   |
| topK              | Limits token selection to top K choices.                      |


> ⚠️ **Note**
> You can check the pricing 💲details of the model you are using from OpenAI [here](https://platform.openai.com/docs/pricing).
> This way you can select a better model that fits your budget.


# FreeAI Claude Code

Use the official Claude Code CLI with **free-tier or local AI models** through a compatible provider. This project does not create Anthropic API keys, unlock paid Claude plans, or provide unlimited free inference.

## What this project does

- Explains how to connect Claude Code to providers that offer free model quotas.
- Includes a local Ollama option that does not require a hosted API key.
- Includes safe configuration templates.
- Keeps provider credentials out of Git.

## Choose a route

| Route | Cost | What you need |
|---|---|---|
| OpenRouter free models | Free models have provider-defined limits and availability | An OpenRouter account and its API key |
| Ollama local models | No per-request API fee | A computer with enough RAM/storage to run a model |

Free quotas, model names, and provider policies can change. Check the provider's current dashboard before relying on a model.

## 1. Install prerequisites

1. Install Claude Code using Anthropic's official installation instructions: https://docs.anthropic.com/en/docs/claude-code/overview
2. Choose one provider route below.
3. Never paste API keys into source code, screenshots, public issues, or Git commits.

## 2A. OpenRouter free-model route

1. Create an account at https://openrouter.ai/
2. Create your own API key at https://openrouter.ai/keys
3. Browse currently available free models at https://openrouter.ai/models?pricing=free
4. Copy `settings.openrouter.example.json` to your Claude Code user settings file (usually `~/.claude/settings.json`).
5. Replace `YOUR_OPENROUTER_KEY` with your own key.
6. Replace `YOUR_CURRENT_FREE_MODEL_ID` with an exact model ID shown by OpenRouter.
7. Restart Claude Code.

The example uses the Anthropic-compatible OpenRouter endpoint. Model availability, tool support, rate limits, and free quotas are controlled by OpenRouter and individual model providers.

## 2B. Local Ollama route (no hosted API key)

1. Install Ollama: https://ollama.com/
2. Download a model that fits your computer's hardware. Browse models at https://ollama.com/library
3. Start Ollama and download a model, for example:

```bash
ollama pull qwen2.5-coder:7b
```

4. Copy `settings.ollama.example.json` to `~/.claude/settings.json`.
5. Set `ANTHROPIC_MODEL` to the exact model tag you downloaded.
6. Restart Claude Code.

Local models use your computer's resources. Tool calling and long-context performance vary by model. A model being free to download does not mean it will run well on every device.

## 3. Configuration files

- `settings.openrouter.example.json` — hosted free-model configuration template.
- `settings.ollama.example.json` — local Ollama configuration template.
- `.env.example` — environment-variable reference only; it contains no working credentials.

Claude Code settings are user-specific. Back up an existing settings file before replacing it.

## Security

- Never commit real API keys.
- Keep `.env` and personal settings files out of Git.
- If a key is accidentally published, revoke it immediately at the provider.
- Do not use a stranger's token, leaked key, shared account, or unauthorized proxy.
- This project is independent and is not affiliated with Anthropic, OpenRouter, or Ollama.

## Troubleshooting

- **401 / 403:** check that your own provider key is valid and has access to the selected model.
- **404 / model not found:** copy the exact current model ID from the provider.
- **429 / rate limit:** wait for the provider's reset or select another model that you are authorized to use.
- **Tool calls fail:** choose a model that supports tool calling; not every free model is suitable for coding agents.
- **Ollama connection error:** confirm Ollama is running and the model is downloaded.

## Reference projects

This guide was informed by the public architecture and setup ideas in:

- https://github.com/junfiop/FREE-CLAUDE-CODE
- https://github.com/Rishurajgautam24/free-claude-code
- https://github.com/nejib1/Free-LLM

Those projects are independent upstream projects. This repository contains its own setup documentation and configuration templates, not copied upstream source code.

## License

MIT. See [LICENSE](LICENSE).

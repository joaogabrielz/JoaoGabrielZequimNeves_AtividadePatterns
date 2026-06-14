# Design Patterns – Atividade Individual

Implementação de 3 Design Patterns em Java:

| Categoria       | Pattern    | Pasta          |
|-----------------|------------|----------------|
| Criacional      | Builder    | `builder/`     |
| Estrutural      | Decorator  | `decorator/`   |
| Comportamental  | Observer   | `observer/`    |

---

## Como rodar cada projeto

Entre na pasta `src/` do pattern desejado, compile e execute:

```bash
cd observer/src
javac *.java && java Main

cd ../../builder/src
javac *.java && java Main

cd ../../decorator/src
javac *.java && java Main
```

---

## Observer (Comportamental)

**Contexto:** `WeatherStation` notifica observers quando a temperatura muda.

**Classes:**
- `TemperatureObserver` – interface com `onTemperatureChanged(double temp)`
- `WeatherStation` – mantém lista de observers e notifica ao atualizar temperatura
- `ConsoleDisplay` – imprime a temperatura no console
- `FanController` – liga/desliga ventilador conforme temperatura > 28°C

**Saída esperada:**
```
Display: temperatura = 26.0
Ventilador: DESLIGAR
Display: temperatura = 30.0
Ventilador: LIGAR
Ventilador: DESLIGAR
```

---

## Builder (Criacional)

**Contexto:** Montagem de computadores personalizados com componentes opcionais.

**Classes:**
- `Computador` – produto final com atributos como processador, RAM, etc.
- `Computador.ComputadorBuilder` – builder interno com fluent API

**Saída esperada:**
```
=== Computador Básico ===
Processador: Intel Core i5
RAM: 8GB
Armazenamento: 256GB SSD
Placa de vídeo: N/A
Sistema operacional: N/A

=== Computador Gamer ===
Processador: Intel Core i9
RAM: 32GB
Armazenamento: 1TB SSD
Placa de vídeo: NVIDIA RTX 4070
Sistema operacional: N/A
```

---

## Decorator (Estrutural)

**Contexto:** Sistema de notificações que combina canais (Email, SMS, Slack) dinamicamente.

**Classes:**
- `Notifier` – interface base
- `EmailNotifier` – componente concreto
- `NotifierDecorator` – decorator abstrato
- `SmsDecorator` / `SlackDecorator` – decorators concretos

**Saída esperada:**
```
Enviando EMAIL: Olá

Enviando EMAIL: Promoção
Enviando SLACK: Promoção

Enviando EMAIL: Sistema fora
Enviando SMS: Sistema fora
Enviando SLACK: Sistema fora
```

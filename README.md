# KeihiSnap

レシートを撮影して経費を記録し、申請から承認までを行うモバイルアプリ。
Kotlin Multiplatform（Android・iOS）で構築し、Compose Multiplatform で UI を共有する。

> 公開リポジトリで設計力を示すための題材です。商用リリースは目的ではなく、コードを読んだエンジニアに設計判断が伝わることを重視しています。

## 主な機能

- レシート画像の撮影・選択と、端末内での文字認識（金額・日付・支払先を自動抽出）
- 経費の登録・編集・削除（入力値の検証付き）
- 申請 -> 承認 / 差戻し -> 再申請のワークフロー（2ロール: 申請者・承認者）
- オフラインファースト（ローカル DB を唯一の参照元とし、送信キューで自動同期）
- 競合解決（ステータスはサーバー優先、本文は新しい方を採用）
- 一覧のページング・絞り込み・キーワード検索

詳細な要件は [`doc/要件定義_KeihiSnap.md`](doc/要件定義_KeihiSnap.md) を参照。

## アーキテクチャ

**Clean Architecture + MVVM**。依存方向は `presentation -> domain <- data` の一方向。

```
:androidApp        Android エントリ
iosApp/            iOS エントリ（Xcode）
:shared            共有 UI・ナビゲーション・DI の組み立て
:feature-*         画面ごとの機能モジュール（計画中）
:domain            Entity・Value Object・UseCase・Repository interface
:data              RepositoryImpl・Room・Ktor / Supabase・送信キュー
:core-ui           テーマ・共通コンポーネント（計画中）
:core-testing      Fake・テスト用ビルダー（計画中）
```

> 現在は `:androidApp` と `:shared` の2モジュール構成です。

## 技術スタック

| カテゴリ | 技術 |
|---|---|
| 言語 | Kotlin 2.4 |
| UI | Compose Multiplatform 1.13 / Material 3 |
| DI | Koin 4.2 |
| ビルド | Gradle 9.9 / AGP 9.3 |
| Android | minSdk 33 / targetSdk 37 |
| iOS | Xcode / SwiftUI（エントリポイント） |

### 計画中（未導入）

Room (KMP), Ktor Client, supabase-kt, WorkManager, Paging 3, CameraX, ML Kit Text Recognition v2, kotlinx-datetime, kotlinx-serialization

## 必要なもの

### 共通

- **JDK 21**（Gradle デーモンが Azul Zulu 21 を自動取得する設定済み）
- **Git**

### Android

- **Android Studio** Ladybug 以降（Kotlin Multiplatform プラグイン対応）
- **Android SDK** API 37（Android Studio の SDK Manager からインストール）

### iOS（iOS ビルドを行う場合）

- **macOS**
- **Xcode** 16 以降
- **CocoaPods**（使用している場合。現在は未使用）

## セットアップ

```bash
# 1. リポジトリのクローン
git clone https://github.com/<your-username>/KeihiSnap.git
cd KeihiSnap

# 2. Android ビルドの確認
./gradlew :androidApp:assembleDebug
```

> demo フレーバーでは API キーなしで clone 直後にビルド・実行できます。

### iOS

```bash
# Xcode でプロジェクトを開く
open iosApp/iosApp.xcodeproj
```

Xcode 上でシミュレータまたは実機を選択して実行する。

## ビルドと実行

### Android

```bash
# デバッグビルド
./gradlew :androidApp:assembleDebug

# Android Studio から実行
# Run widget で androidApp の実行構成を選択して実行
```

### iOS

`iosApp/` ディレクトリを Xcode で開き、Run ボタンで実行する。

## テスト

```bash
# Android ホストテスト（共通コード + Android 固有）
./gradlew :shared:testAndroidHostTest

# iOS シミュレータテスト（macOS のみ）
./gradlew :shared:iosSimulatorArm64Test
```

## プロジェクト構成

```
KeihiSnap/
├── androidApp/          # Android アプリのエントリポイント
│   └── src/main/kotlin/ #   MainActivity
├── iosApp/              # iOS アプリのエントリポイント
│   └── iosApp/          #   SwiftUI の App・ContentView
├── shared/              # KMP 共有モジュール
│   └── src/
│       ├── commonMain/  #   共通コード（Compose UI・ロジック）
│       ├── androidMain/ #   Android 固有の実装
│       ├── iosMain/     #   iOS 固有の実装
│       ├── commonTest/  #   共通テスト
│       ├── androidHostTest/ # Android ホストテスト
│       └── iosTest/     #   iOS テスト
├── doc/                 # 要件定義書
├── gradle/              # Gradle Wrapper・バージョンカタログ
└── CLAUDE.md            # Claude Code 向けのガイドライン
```

## Build Flavor

| フレーバー | バックエンド | API キー | 用途 |
|---|---|---|---|
| `demo` | インメモリ Fake（遅延・失敗を設定可能） | 不要 | 開発・レビュー・clone 直後の動作確認 |
| `prod` | Supabase（Auth / Postgres / Storage） | 必要 | 本番相当の動作確認 |

prod フレーバーを使う場合は `local.properties` に Supabase の接続情報を設定する（詳細は別途ドキュメント化予定）。

## ステータス遷移

```
下書き (Draft)
  │ 申請（申請者）
  v
申請中 (Submitted) ──取り下げ（申請者）──> 下書き (Draft)
  │         │
  │ 承認    │ 差戻し
  │（承認者）│（承認者）
  v         v
承認済み   差戻し (Rejected) ──再申請（申請者）──> 申請中 (Submitted)
(Approved)
```

## ドキュメント

- [要件定義書](doc/要件定義_KeihiSnap.md) — 機能要件(F-01〜F-20)・非機能要件(NF-01〜NF-12)・ユースケース(UC-01〜UC-12)

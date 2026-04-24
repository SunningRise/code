import { reactive, computed } from 'vue';
import zh from './zh';
import en from './en';

type Locale = 'zh' | 'en';

const messages: Record<Locale, typeof zh> = { zh, en };

const state = reactive<{ locale: Locale }>({ locale: 'zh' });

export function setLocale(locale: Locale) {
  state.locale = locale;
}

export function getLocale(): Locale {
  return state.locale;
}

export const localeLabel = computed(() => state.locale === 'zh' ? '中' : 'EN');

export function t(key: string): string {
  const keys = key.split('.');
  let result: any = messages[state.locale];
  for (const k of keys) {
    result = result?.[k];
  }
  return result ?? key;
}
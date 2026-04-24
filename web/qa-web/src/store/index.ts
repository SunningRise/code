import { reactive } from 'vue';
import patientData from '../data/patient-user.json';
import questionData from '../data/question-list.json';

export interface Doctor {
  id: string;
  username: string;
  name: string;
  nameEn: string;
  title: string;
  titleEn: string;
  department: string;
  departmentEn: string;
  avatar: string;
  experience: string;
  experienceEn: string;
  specialties: string[];
  specialtiesEn: string[];
  isActive: boolean;
}

export interface Patient {
  id: string;
  name: string;
  nameEn?: string;
  birthday: string;
  phone: string;
  gender: string;
  username?: string;
  password?: string;
}

export interface Question {
  id: string;
  patientId: string;
  patientName: string;
  doctorId: string;
  doctorName: string;
  question: string;
  submitTime: string;
  status: 'pending' | 'answered';
  answer: string | null;
  answerTime: string | null;
}

interface State {
  doctors: Doctor[];
  patients: Patient[];
  questions: Question[];
  currentDoctor: Doctor | null;
  currentPatient: Patient | null;
}

const API_BASE = 'http://localhost:8080/api';

const defaultPatient: Patient = {
  id: 'patient_admin',
  name: '系统用户',
  nameEn: 'System User',
  birthday: '2000-01-01',
  phone: '',
  gender: '',
  username: 'admin',
  password: '123',
};

const state = reactive<State>({
  doctors: [],
  patients: [...patientData as Patient[], defaultPatient],
  questions: questionData as Question[],
  currentDoctor: null,
  currentPatient: null,
});

export const store = {
  state,

  async fetchDoctors(): Promise<void> {
    try {
      const res = await fetch(`${API_BASE}/doctors`);
      if (res.ok) {
        state.doctors = await res.json();
      }
    } catch (e) {
      console.error('Failed to fetch doctors:', e);
    }
  },

  async fetchActiveDoctors(): Promise<void> {
    try {
      const res = await fetch(`${API_BASE}/doctors/active`);
      if (res.ok) {
        state.doctors = await res.json();
      }
    } catch (e) {
      console.error('Failed to fetch active doctors:', e);
    }
  },

  loginDoctor(username: string, password: string): Doctor | null {
    const doctor = state.doctors.find(
      d => d.username === username && d.password === password
    );
    if (doctor) {
      state.currentDoctor = doctor;
      return doctor;
    }
    return null;
  },

  logoutDoctor() {
    state.currentDoctor = null;
  },

  verifyPatient(name: string, birthday: string): Patient {
    let patient = state.patients.find(
      p => p.name === name && p.birthday === birthday
    );

    if (!patient) {
      patient = {
        id: `patient${Date.now()}`,
        name,
        birthday,
        phone: '',
        gender: '',
      };
      state.patients.push(patient);
    }

    state.currentPatient = patient;
    return patient;
  },

  loginPatient(username: string, password: string): Patient | null {
    const patient = state.patients.find(
      p => p.username === username && p.password === password
    );
    if (patient) {
      state.currentPatient = patient;
      return patient;
    }
    return null;
  },

  logoutPatient() {
    state.currentPatient = null;
  },

  getQuestionsByDoctor(doctorId: string): Question[] {
    return state.questions.filter(q => q.doctorId === doctorId);
  },

  getQuestionsByPatient(patientId: string): Question[] {
    return state.questions.filter(q => q.patientId === patientId);
  },

  addQuestion(question: Omit<Question, 'id' | 'submitTime' | 'status' | 'answer' | 'answerTime'>): Question {
    const newQuestion: Question = {
      ...question,
      id: `q${Date.now()}`,
      submitTime: new Date().toISOString(),
      status: 'pending',
      answer: null,
      answerTime: null,
    };
    state.questions.push(newQuestion);
    return newQuestion;
  },

  answerQuestion(questionId: string, answer: string) {
    const question = state.questions.find(q => q.id === questionId);
    if (question) {
      question.status = 'answered';
      question.answer = answer;
      question.answerTime = new Date().toISOString();
    }
  },

  markQuestionAsAnswered(questionId: string) {
    const question = state.questions.find(q => q.id === questionId);
    if (question) {
      question.status = 'answered';
      question.answer = '已口述解答';
      question.answerTime = new Date().toISOString();
    }
  },

  getDoctorByUsername(username: string): Doctor | undefined {
    return state.doctors.find(d => d.username === username);
  },

  getActiveDoctors(): Doctor[] {
    return state.doctors.filter(d => d.isActive);
  },

  getStatistics() {
    const totalDoctors = state.doctors.length;
    const totalQuestions = state.questions.length;
    const activeSessions = state.questions.filter(q => q.status === 'pending').length;
    const totalSessions = state.doctors.filter(d => d.isActive).length;

    return {
      totalDoctors,
      totalQuestions,
      activeSessions,
      totalSessions,
    };
  },
};
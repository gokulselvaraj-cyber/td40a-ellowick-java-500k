// Small HTTP helper used by the screen handlers.
export const api = {
  post(path, body) {
    return fetch(path, { method: "POST", body: JSON.stringify({ caseId: body }) });
  },
};
